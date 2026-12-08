package com.academicerp.fee.service;

import com.academicerp.fee.dto.BillDetail;
import com.academicerp.fee.dto.BillSummary;
import com.academicerp.fee.entity.FeeBill;
import com.academicerp.fee.entity.FeePayment;
import com.academicerp.fee.entity.Student;
import com.academicerp.fee.exception.ApiException;
import com.academicerp.fee.repository.FeeBillRepository;
import com.academicerp.fee.repository.FeePaymentRepository;
import com.academicerp.fee.repository.StudentRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

/** Business rules of Use Case 6.1. The student is always identified by the logged-in email. */
@Service
public class StudentFeeService {

    private final StudentRepository students;
    private final FeeBillRepository bills;
    private final FeePaymentRepository payments;
    private final BillMapper mapper;

    public StudentFeeService(StudentRepository students, FeeBillRepository bills,
                             FeePaymentRepository payments, BillMapper mapper) {
        this.students = students;
        this.bills = bills;
        this.payments = payments;
        this.mapper = mapper;
    }

    /** Bills of this student that still have an amount to be paid. */
    @Transactional(readOnly = true)
    public List<BillSummary> dueBills(String email) {
        Student student = findStudent(email);
        return bills.findByStudentIdOrderByDueDateAscIdAsc(student.getId()).stream()
                .map(bill -> mapper.toSummary(bill, paymentsOf(bill.getId())))
                .filter(summary -> summary.remainingAmount().signum() > 0)
                .toList();
    }

    @Transactional(readOnly = true)
    public BillDetail billDetail(String email, Long billId) {
        Student student = findStudent(email);
        FeeBill bill = bills.findByIdAndStudentId(billId, student.getId())
                .orElseThrow(this::billNotFound);
        return mapper.toDetail(bill, paymentsOf(billId));
    }

    /**
     * Records one instalment. The bill row is locked until commit. READ_COMMITTED makes sure
     * that, after waiting for the lock, we see instalments committed by the other request.
     */
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public BillDetail pay(String email, Long billId, BigDecimal amount) {
        Student student = findStudent(email);
        FeeBill bill = bills.findForPayment(billId, student.getId())
                .orElseThrow(this::billNotFound);

        List<FeePayment> existing = paymentsOf(billId);
        BigDecimal remaining = bill.getTotalAmount().subtract(mapper.totalPaid(existing));

        if (remaining.signum() <= 0) {
            throw new ApiException(HttpStatus.CONFLICT, "This bill is already fully paid.");
        }
        if (amount.compareTo(remaining) > 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Amount cannot be more than the remaining balance of ₹" + remaining.toPlainString() + ".");
        }

        int nextNumber = existing.size() + 1;
        String reference = "PAY-" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
        payments.save(new FeePayment(bill, nextNumber, amount, LocalDateTime.now(), reference));

        return mapper.toDetail(bill, paymentsOf(billId));
    }

    private Student findStudent(String email) {
        return students.findByUserEmailIgnoreCase(email)
                .orElseThrow(() -> new ApiException(HttpStatus.FORBIDDEN,
                        "No student record is linked to this account."));
    }

    private List<FeePayment> paymentsOf(Long billId) {
        return payments.findByBillIdOrderByInstalmentNoAsc(billId);
    }

    /** Same answer for "does not exist" and "belongs to someone else". */
    private ApiException billNotFound() {
        return new ApiException(HttpStatus.NOT_FOUND, "Bill not found.");
    }
}

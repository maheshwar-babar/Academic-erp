package com.academicerp.fee.service;

import com.academicerp.fee.dto.BillSummary;
import com.academicerp.fee.repository.FeeBillRepository;
import com.academicerp.fee.repository.FeePaymentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Read-only view of payment progress for the Admin role. */
@Service
public class AdminFeeService {

    private final FeeBillRepository bills;
    private final FeePaymentRepository payments;
    private final BillMapper mapper;

    public AdminFeeService(FeeBillRepository bills, FeePaymentRepository payments, BillMapper mapper) {
        this.bills = bills;
        this.payments = payments;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<BillSummary> allBills() {
        return bills.findAllByOrderByDueDateAscIdAsc().stream()
                .map(bill -> mapper.toSummary(bill, payments.findByBillIdOrderByInstalmentNoAsc(bill.getId())))
                .toList();
    }
}

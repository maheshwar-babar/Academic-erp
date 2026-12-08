package com.academicerp.fee.service;

import com.academicerp.fee.dto.BillDetail;
import com.academicerp.fee.dto.BillSummary;
import com.academicerp.fee.dto.PaymentResponse;
import com.academicerp.fee.entity.FeeBill;
import com.academicerp.fee.entity.FeePayment;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Component;

/** Converts entities to DTOs and calculates paid and remaining amounts. */
@Component
public class BillMapper {

    public BigDecimal totalPaid(List<FeePayment> payments) {
        return payments.stream()
                .map(FeePayment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BillSummary toSummary(FeeBill bill, List<FeePayment> payments) {
        BigDecimal paid = totalPaid(payments);
        BigDecimal remaining = bill.getTotalAmount().subtract(paid);

        String status;
        if (remaining.signum() <= 0) {
            status = "PAID";
        } else if (paid.signum() > 0) {
            status = "PARTIALLY_PAID";
        } else {
            status = "UNPAID";
        }

        return new BillSummary(bill.getId(), bill.getTitle(), bill.getDueDate(),
                bill.getTotalAmount(), paid, remaining, payments.size(), status,
                bill.getStudent().getFullName(), bill.getStudent().getRollNumber());
    }

    public BillDetail toDetail(FeeBill bill, List<FeePayment> payments) {
        List<PaymentResponse> history = payments.stream()
                .map(p -> new PaymentResponse(p.getInstalmentNo(), p.getAmount(),
                        p.getPaidAt(), p.getReferenceNo()))
                .toList();
        return new BillDetail(toSummary(bill, payments), history);
    }
}

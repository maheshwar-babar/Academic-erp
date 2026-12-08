package com.academicerp.fee.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BillSummary(
        Long id,
        String title,
        LocalDate dueDate,
        BigDecimal totalAmount,
        BigDecimal paidAmount,
        BigDecimal remainingAmount,
        int instalmentsPaid,
        String status,
        String studentName,
        String rollNumber) {
}

package com.academicerp.fee.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(int instalmentNo, BigDecimal amount, LocalDateTime paidAt, String referenceNo) {
}

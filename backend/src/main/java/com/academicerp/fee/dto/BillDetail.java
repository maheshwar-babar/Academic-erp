package com.academicerp.fee.dto;

import java.util.List;

public record BillDetail(BillSummary bill, List<PaymentResponse> payments) {
}

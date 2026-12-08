package com.academicerp.fee.controller;

import com.academicerp.fee.dto.BillDetail;
import com.academicerp.fee.dto.BillSummary;
import com.academicerp.fee.dto.PaymentRequest;
import com.academicerp.fee.service.StudentFeeService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student/bills")
public class StudentFeeController {

    private final StudentFeeService feeService;

    public StudentFeeController(StudentFeeService feeService) {
        this.feeService = feeService;
    }

    @GetMapping
    public List<BillSummary> dueBills(Principal principal) {
        return feeService.dueBills(principal.getName());
    }

    @GetMapping("/{billId}")
    public BillDetail billDetail(Principal principal, @PathVariable("billId") Long billId) {
        return feeService.billDetail(principal.getName(), billId);
    }

    @PostMapping("/{billId}/payments")
    @ResponseStatus(HttpStatus.CREATED)
    public BillDetail pay(Principal principal, @PathVariable("billId") Long billId,
                          @Valid @RequestBody PaymentRequest request) {
        return feeService.pay(principal.getName(), billId, request.amount());
    }
}

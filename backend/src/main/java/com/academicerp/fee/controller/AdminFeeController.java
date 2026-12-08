package com.academicerp.fee.controller;

import com.academicerp.fee.dto.BillSummary;
import com.academicerp.fee.service.AdminFeeService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminFeeController {

    private final AdminFeeService adminFeeService;

    public AdminFeeController(AdminFeeService adminFeeService) {
        this.adminFeeService = adminFeeService;
    }

    @GetMapping("/api/admin/bills")
    public List<BillSummary> allBills() {
        return adminFeeService.allBills();
    }
}

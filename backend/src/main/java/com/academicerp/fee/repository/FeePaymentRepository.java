package com.academicerp.fee.repository;

import com.academicerp.fee.entity.FeePayment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeePaymentRepository extends JpaRepository<FeePayment, Long> {
    List<FeePayment> findByBillIdOrderByInstalmentNoAsc(Long billId);
}

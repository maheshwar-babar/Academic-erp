package com.academicerp.fee.repository;

import com.academicerp.fee.entity.FeeBill;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FeeBillRepository extends JpaRepository<FeeBill, Long> {

    List<FeeBill> findByStudentIdOrderByDueDateAscIdAsc(Long studentId);

    List<FeeBill> findAllByOrderByDueDateAscIdAsc();

    Optional<FeeBill> findByIdAndStudentId(Long id, Long studentId);

    /** SELECT ... FOR UPDATE: only one payment at a time can work on a bill. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from FeeBill b where b.id = :billId and b.student.id = :studentId")
    Optional<FeeBill> findForPayment(@Param("billId") Long billId, @Param("studentId") Long studentId);
}

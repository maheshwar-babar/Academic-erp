package com.academicerp.fee.repository;

import com.academicerp.fee.entity.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUserEmailIgnoreCase(String email);
}

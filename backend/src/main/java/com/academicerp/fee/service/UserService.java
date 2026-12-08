package com.academicerp.fee.service;

import com.academicerp.fee.dto.UserResponse;
import com.academicerp.fee.entity.AppUser;
import com.academicerp.fee.entity.Student;
import com.academicerp.fee.exception.ApiException;
import com.academicerp.fee.repository.AppUserRepository;
import com.academicerp.fee.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final AppUserRepository users;
    private final StudentRepository students;

    public UserService(AppUserRepository users, StudentRepository students) {
        this.users = users;
        this.students = students;
    }

    @Transactional(readOnly = true)
    public UserResponse currentUser(String email) {
        AppUser user = users.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ApiException(HttpStatus.FORBIDDEN,
                        "This Google account is not registered in the Academic ERP."));
        Student student = students.findByUserEmailIgnoreCase(email).orElse(null);
        return new UserResponse(user.getEmail(), user.getRole().name(),
                student == null ? user.getRole().name() : student.getFullName(),
                student == null ? null : student.getRollNumber());
    }
}

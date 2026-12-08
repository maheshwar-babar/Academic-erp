package com.academicerp.fee.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private AppUser user;

    @Column(name = "roll_number", nullable = false, unique = true, length = 20)
    private String rollNumber;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    protected Student() {
    }

    public Student(AppUser user, String rollNumber, String fullName) {
        this.user = user;
        this.rollNumber = rollNumber;
        this.fullName = fullName;
    }

    public Long getId() { return id; }
    public AppUser getUser() { return user; }
    public String getRollNumber() { return rollNumber; }
    public String getFullName() { return fullName; }
}

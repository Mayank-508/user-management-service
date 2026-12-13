package com.lending.auth.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    @Column(nullable = false)
    private String fullName;
    private String department;
    private String designation;
    @Column(nullable = false)
    private boolean manager;

    protected Employee() {
    }

    public Employee(User user, String fullName, String department, String designation, boolean manager) {
        this.user = user;
        this.fullName = fullName;
        this.department = department;
        this.designation = designation;
        this.manager = manager;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public boolean isManager() {
        return manager;
    }
}

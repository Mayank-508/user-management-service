package com.lending.auth.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "borrower_profiles")
public class BorrowerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    private String fullName;
    private String phone;
    private String address;

    protected BorrowerProfile() {
    }

    public BorrowerProfile(User user, String fullName, String phone, String address) {
        this.user = user;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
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

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }
}

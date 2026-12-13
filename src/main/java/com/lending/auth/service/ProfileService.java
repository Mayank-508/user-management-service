package com.lending.auth.service;

import com.lending.auth.dto.MeResponse;
import com.lending.auth.entity.*;
import com.lending.auth.repository.*;
import com.lending.auth.security.CustomUserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileService {
    private final AdminRepository admins;
    private final EmployeeRepository employees;
    private final BorrowerProfileRepository borrowers;

    public ProfileService(AdminRepository admins, EmployeeRepository employees, BorrowerProfileRepository borrowers) {
        this.admins = admins;
        this.employees = employees;
        this.borrowers = borrowers;
    }

    @Transactional(readOnly = true)
    public MeResponse getMe(CustomUserDetails principal) {
        User user = principal.getUser();
        boolean borrower = borrowers.findByUserId(user.getId()).isPresent();
        if (user.getRole() == Role.ADMIN) {
            Admin a = admins.findByUserId(user.getId()).orElse(null);
            return new MeResponse(user.getId(), user.getEmail(), "ADMIN", "ADMIN", a == null ? null : a.getFullName(), null, null, null, borrower);
        }
        if (user.getRole() == Role.EMPLOYEE) {
            Employee e = employees.findByUserId(user.getId()).orElse(null);
            return new MeResponse(user.getId(), user.getEmail(), "EMPLOYEE", "EMPLOYEE", e == null ? null : e.getFullName(),
                    e == null ? null : e.getDepartment(), e == null ? null : e.getDesignation(), e == null ? null : e.isManager(), borrower);
        }
        return new MeResponse(user.getId(), user.getEmail(), "CUSTOMER", "CUSTOMER", null, null, null, null, borrower);
    }
}

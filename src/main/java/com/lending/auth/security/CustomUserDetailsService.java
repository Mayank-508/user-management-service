package com.lending.auth.security;

import com.lending.auth.entity.*;
import com.lending.auth.entity.User;
import com.lending.auth.repository.*;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository users;
    private final EmployeeRepository employees;

    public CustomUserDetailsService(UserRepository users, EmployeeRepository employees) {
        this.users = users;
        this.employees = employees;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = users.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        Employee employee = user.getRole() == Role.EMPLOYEE ? employees.findByUserId(user.getId()).orElse(null) : null;
        return new CustomUserDetails(user, employee);
    }
}

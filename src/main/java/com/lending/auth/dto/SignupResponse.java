
package com.lending.auth.dto;

import com.lending.auth.entity.Role;
import jakarta.validation.constraints.*;

public record SignupResponse( String email,
                           Role role) {
}

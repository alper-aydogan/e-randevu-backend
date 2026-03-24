package com.alper.e_randevu.dto;

import com.alper.e_randevu.entity.Role;
import lombok.Data;

@Data
public class RegistrationRequest {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private Role role;
}

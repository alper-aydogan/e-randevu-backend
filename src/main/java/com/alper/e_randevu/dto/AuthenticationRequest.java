package com.alper.e_randevu.dto;

import lombok.Data;

@Data
public class AuthenticationRequest {
    private String username;
    private String password;
}
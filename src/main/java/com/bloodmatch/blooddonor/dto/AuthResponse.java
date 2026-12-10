package com.bloodmatch.blooddonor.dto;

import com.bloodmatch.blooddonor.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponse {

    private String message;

    private String email;

    private Role role;
}
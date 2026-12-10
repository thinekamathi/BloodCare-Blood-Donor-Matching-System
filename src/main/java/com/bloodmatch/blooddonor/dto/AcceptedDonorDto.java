package com.bloodmatch.blooddonor.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AcceptedDonorDto {

    private String donorName;
    private String phone;
    private String email;
}
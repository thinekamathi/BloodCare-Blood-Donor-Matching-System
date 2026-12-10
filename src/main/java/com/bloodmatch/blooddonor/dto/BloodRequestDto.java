package com.bloodmatch.blooddonor.dto;

import com.bloodmatch.blooddonor.enums.BloodGroup;
import com.bloodmatch.blooddonor.enums.Urgency;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BloodRequestDto {

    @NotNull
    private Long requesterId;

    @NotNull
    private BloodGroup bloodGroup;

    @NotNull
    @Min(1)
    private Integer unitsNeeded;

    @NotNull
    private Urgency urgency;

    @NotBlank
    private String patientName;

    @NotBlank
    private String hospitalName;

    @NotBlank
    private String hospitalAddress;

    @NotBlank
    private String contactPhone;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;

    private LocalDateTime requiredDateTime;
}

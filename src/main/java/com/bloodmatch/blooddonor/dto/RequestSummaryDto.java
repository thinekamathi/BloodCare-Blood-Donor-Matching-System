package com.bloodmatch.blooddonor.dto;

import com.bloodmatch.blooddonor.enums.BloodGroup;
import com.bloodmatch.blooddonor.enums.RequestStatus;
import com.bloodmatch.blooddonor.enums.Urgency;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
public class RequestSummaryDto {

    private Long requestId;
    private BloodGroup bloodGroup;
    private Integer unitsNeeded;
    private Integer acceptedCount;
    private Integer confirmedCount;
    private Urgency urgency;
    private String hospitalName;
    private RequestStatus status;
    private LocalDateTime createdAt;
    private List<AcceptedDonorDto> acceptedDonors;
}

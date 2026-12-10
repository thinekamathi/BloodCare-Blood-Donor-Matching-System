
package com.bloodmatch.blooddonor.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bloodmatch.blooddonor.dto.BloodRequestForm;
import com.bloodmatch.blooddonor.entity.BloodRequest;
import com.bloodmatch.blooddonor.entity.DonorNotification;
import com.bloodmatch.blooddonor.entity.DonorProfile;
import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.repository.BloodRequestRepository;
import com.bloodmatch.blooddonor.repository.DonorNotificationRepository;
import com.bloodmatch.blooddonor.repository.DonorProfileRepository;
import com.bloodmatch.blooddonor.repository.UserRepository;

@Service
public class BloodRequestService {

    private final BloodRequestRepository bloodRequestRepository;
    private final UserRepository userRepository;
    private final DonorProfileRepository donorProfileRepository;
    private final DonorNotificationRepository notificationRepository;

    public BloodRequestService(
            BloodRequestRepository bloodRequestRepository,
            UserRepository userRepository,
            DonorProfileRepository donorProfileRepository,
            DonorNotificationRepository notificationRepository) {

        this.bloodRequestRepository = bloodRequestRepository;
        this.userRepository = userRepository;
        this.donorProfileRepository = donorProfileRepository;
        this.notificationRepository = notificationRepository;
    }

    @Transactional
    public BloodRequest createRequest(
            String email, BloodRequestForm form) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User account not found"));

        BloodRequest request = new BloodRequest();

        request.setUser(user);
        request.setPatientName(form.getPatientName());
        request.setContactNumber(form.getContactNumber());
        request.setBloodGroup(form.getBloodGroup());
        request.setUnits(form.getUnits());
        request.setHospitalName(form.getHospitalName());
        request.setHospitalAddress(form.getHospitalAddress());
        request.setCity(form.getCity());
        request.setDistrict(form.getDistrict());
        request.setRequiredDate(form.getRequiredDate());
        request.setUrgency(form.getUrgency());

        // First save the blood request
        BloodRequest savedRequest =
                bloodRequestRepository.save(request);

        // Find available donors with the exact same blood group
        List<DonorProfile> matchingDonors =
                donorProfileRepository
                        .findByBloodGroupAndAvailableTrue(
                                savedRequest.getBloodGroup());

        for (DonorProfile donor : matchingDonors) {

            if (donor.getUser() == null) {
                continue;
            }

            // Do not notify the requester about their own donor profile
            if (donor.getUser().getId().equals(user.getId())) {
                continue;
            }

            // Match by same city OR same district
            boolean sameCity = sameLocation(
                    donor.getCity(), savedRequest.getCity());

            boolean sameDistrict = sameLocation(
                    donor.getDistrict(), savedRequest.getDistrict());

            if (!sameCity && !sameDistrict) {
                continue;
            }

            // Prevent duplicate notifications
            boolean alreadyNotified =
                    notificationRepository
                            .existsByDonorIdAndBloodRequestId(
                                    donor.getUser().getId(),
                                    savedRequest.getId());

            if (alreadyNotified) {
                continue;
            }

            DonorNotification notification =
                    new DonorNotification();

            notification.setDonor(donor.getUser());
            notification.setBloodRequest(savedRequest);

            notification.setMessage(
                    "A blood request matching your blood group and location is available. "
                    + "Blood Group: "
                    + savedRequest.getBloodGroup()
                    + ", Hospital: "
                    + savedRequest.getHospitalName());

            notificationRepository.save(notification);
        }

        return savedRequest;
    }

    private boolean sameLocation(String first, String second) {

        if (first == null || second == null) {
            return false;
        }

        if (first.isBlank() || second.isBlank()) {
            return false;
        }

        return first.trim().equalsIgnoreCase(second.trim());
    }
}

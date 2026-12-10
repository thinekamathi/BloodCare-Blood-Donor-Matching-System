
package com.bloodmatch.blooddonor.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bloodmatch.blooddonor.dto.DonorRegistrationRequest;
import com.bloodmatch.blooddonor.entity.DonorProfile;
import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.repository.DonorProfileRepository;
import com.bloodmatch.blooddonor.repository.UserRepository;

@Service
public class DonorProfileService {

    private final DonorProfileRepository donorProfileRepository;
    private final UserRepository userRepository;

    public DonorProfileService(
            DonorProfileRepository donorProfileRepository,
            UserRepository userRepository) {
        this.donorProfileRepository = donorProfileRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public DonorProfile registerDonor(
            String currentEmail,
            DonorRegistrationRequest request) {

        User user = userRepository.findByEmail(currentEmail)
                .orElseThrow(() ->
                        new RuntimeException("User account not found"));

        if (donorProfileRepository.findByUserId(user.getId()).isPresent()) {
            throw new RuntimeException("Donor profile already exists");
        }

        userRepository.findByEmail(request.getEmail())
                .filter(existingUser -> !existingUser.getId().equals(user.getId()))
                .ifPresent(existingUser -> {
                    throw new RuntimeException(
                            "This email is already registered with another account");
                });

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        userRepository.save(user);

        DonorProfile donor = new DonorProfile();
        donor.setUser(user);
        donor.setBloodGroup(request.getBloodGroup());
        donor.setAddress(request.getAddress());
        donor.setArea(request.getArea());
        donor.setCity(request.getCity());
        donor.setDistrict(request.getDistrict());
        donor.setState(request.getState());
        donor.setPincode(request.getPincode());

        return donorProfileRepository.save(donor);
    }
}

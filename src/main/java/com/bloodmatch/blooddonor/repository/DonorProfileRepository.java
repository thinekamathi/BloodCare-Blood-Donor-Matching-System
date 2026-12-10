package com.bloodmatch.blooddonor.repository;

import com.bloodmatch.blooddonor.entity.DonorProfile;
import com.bloodmatch.blooddonor.enums.BloodGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DonorProfileRepository extends JpaRepository<DonorProfile, Long> {

    Optional<DonorProfile> findByUserId(Long userId);

    List<DonorProfile> findByBloodGroupAndAvailableTrue(BloodGroup bloodGroup);

    List<DonorProfile> findByAvailableTrue();
}


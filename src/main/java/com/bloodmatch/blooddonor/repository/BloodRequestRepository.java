
package com.bloodmatch.blooddonor.repository;

import com.bloodmatch.blooddonor.entity.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BloodRequestRepository
        extends JpaRepository<BloodRequest, Long> {

    List<BloodRequest> findByUserIdOrderByCreatedAtDesc(Long userId);
}

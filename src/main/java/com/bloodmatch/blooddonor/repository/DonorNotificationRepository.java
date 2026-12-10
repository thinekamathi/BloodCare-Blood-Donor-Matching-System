
package com.bloodmatch.blooddonor.repository;

import com.bloodmatch.blooddonor.entity.DonorNotification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DonorNotificationRepository
        extends JpaRepository<DonorNotification, Long> {

    List<DonorNotification> findByDonorIdOrderByCreatedAtDesc(Long donorId);

    Optional<DonorNotification> findByIdAndDonorId(
            Long id, Long donorId);

    boolean existsByDonorIdAndBloodRequestId(
            Long donorId, Long requestId);

    List<DonorNotification> findByBloodRequestIdAndAcceptedTrue(
            Long requestId);

    Optional<DonorNotification> findByBloodRequestIdAndDonorIdAndAcceptedTrue(
            Long requestId, Long donorId);
}

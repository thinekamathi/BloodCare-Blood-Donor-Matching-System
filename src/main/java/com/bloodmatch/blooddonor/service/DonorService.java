package com.bloodmatch.blooddonor.service;

import com.bloodmatch.blooddonor.entity.*;
import com.bloodmatch.blooddonor.enums.RequestStatus;
import com.bloodmatch.blooddonor.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DonorService {

    private final DonorNotificationRepository notificationRepository;
    private final BloodRequestRepository requestRepository;
    private final UserRepository userRepository;

    public DonorService(
            DonorNotificationRepository notificationRepository,
            BloodRequestRepository requestRepository,
            UserRepository userRepository) {

        this.notificationRepository = notificationRepository;
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    public List<DonorNotification> getNotifications(Long donorId) {

        return notificationRepository
                .findByDonorIdOrderByCreatedAtDesc(donorId);
    }

    @Transactional
    public String acceptRequest(Long notificationId, Long donorId) {

        DonorNotification notification =
                notificationRepository.findByIdAndDonorId(
                        notificationId, donorId)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        BloodRequest request = notification.getBloodRequest();

        if (notification.isResponded()) {
            throw new RuntimeException("You have already responded");
        }

        if (request.getStatus() == RequestStatus.FULFILLED ||
                request.getStatus() == RequestStatus.CANCELLED ||
                request.getStatus() == RequestStatus.EXPIRED) {

            throw new RuntimeException("This request is no longer available");
        }

        if (request.getAcceptedCount() >= request.getUnitsNeeded()) {
            throw new RuntimeException("Required donors already found");
        }

        notification.setAccepted(true);
        notification.setResponded(true);

        request.setAcceptedCount(request.getAcceptedCount() + 1);

        if (request.getAcceptedCount() >= request.getUnitsNeeded()) {
            request.setStatus(RequestStatus.FULFILLED);
        } else {
            request.setStatus(RequestStatus.PARTIALLY_ACCEPTED);
        }

        notificationRepository.save(notification);
        requestRepository.save(request);

        return "Request accepted successfully";
    }

    @Transactional
    public String declineRequest(Long notificationId, Long donorId) {

        DonorNotification notification =
                notificationRepository.findByIdAndDonorId(
                        notificationId, donorId)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        if (notification.isResponded()) {
            throw new RuntimeException("You have already responded");
        }

        notification.setAccepted(false);
        notification.setResponded(true);

        notificationRepository.save(notification);

        return "Request declined successfully";
    }
}
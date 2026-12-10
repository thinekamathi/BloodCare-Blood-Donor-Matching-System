package com.bloodmatch.blooddonor.controller;

import com.bloodmatch.blooddonor.entity.DonorNotification;
import com.bloodmatch.blooddonor.service.DonorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
public class DonorController {

    private final DonorService donorService;

    public DonorController(DonorService donorService) {
        this.donorService = donorService;
    }

    @GetMapping("/{donorId}/notifications")
    public ResponseEntity<List<DonorNotification>> getNotifications(
            @PathVariable Long donorId) {

        return ResponseEntity.ok(
                donorService.getNotifications(donorId)
        );
    }

    @PostMapping("/{donorId}/accept/{notificationId}")
    public ResponseEntity<String> acceptRequest(
            @PathVariable Long donorId,
            @PathVariable Long notificationId) {

        return ResponseEntity.ok(
                donorService.acceptRequest(notificationId, donorId)
        );
    }

    @PostMapping("/{donorId}/decline/{notificationId}")
    public ResponseEntity<String> declineRequest(
            @PathVariable Long donorId,
            @PathVariable Long notificationId) {

        return ResponseEntity.ok(
                donorService.declineRequest(notificationId, donorId)
        );
    }
}

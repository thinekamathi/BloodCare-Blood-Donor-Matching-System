
package com.bloodmatch.blooddonor.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bloodmatch.blooddonor.entity.DonorNotification;
import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.repository.UserRepository;
import com.bloodmatch.blooddonor.service.DonorService;

@Controller
public class DonorNotificationController {

    private final UserRepository userRepository;
    private final DonorService donorService;

    public DonorNotificationController(
            UserRepository userRepository,
            DonorService donorService) {
        this.userRepository = userRepository;
        this.donorService = donorService;
    }

    @GetMapping("/donor/notifications")
    public String notifications(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<DonorNotification> notifications =
                donorService.getNotifications(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("notifications", notifications);

        return "donor-notifications";
    }
}


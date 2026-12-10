
package com.bloodmatch.blooddonor.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.repository.BloodRequestRepository;
import com.bloodmatch.blooddonor.repository.DonorProfileRepository;
import com.bloodmatch.blooddonor.repository.UserRepository;

@Controller
public class DashboardController {

    private final UserRepository userRepository;
    private final DonorProfileRepository donorProfileRepository;
    private final BloodRequestRepository bloodRequestRepository;

    public DashboardController(
            UserRepository userRepository,
            DonorProfileRepository donorProfileRepository,
            BloodRequestRepository bloodRequestRepository) {

        this.userRepository = userRepository;
        this.donorProfileRepository = donorProfileRepository;
        this.bloodRequestRepository = bloodRequestRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check whether this user has submitted a blood request
        boolean hasBloodRequest =
                !bloodRequestRepository
                        .findByUserIdOrderByCreatedAtDesc(user.getId())
                        .isEmpty();

        // Existing request → Requester Dashboard
        if (hasBloodRequest) {
            return "redirect:/requester/dashboard";
        }

        // Registered donor → Donor Dashboard
        boolean donorRegistered =
                donorProfileRepository.findByUserId(user.getId()).isPresent();

        if (donorRegistered) {
            return "redirect:/donor/dashboard";
        }

        // New user → Common Dashboard
        model.addAttribute("userEmail", user.getEmail());

        return "dashboard";
    }
}

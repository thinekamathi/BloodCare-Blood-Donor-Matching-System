
package com.bloodmatch.blooddonor.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bloodmatch.blooddonor.entity.DonorProfile;
import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.repository.DonorProfileRepository;
import com.bloodmatch.blooddonor.repository.UserRepository;

@Controller
public class DonorDashboardController {

    private final UserRepository userRepository;
    private final DonorProfileRepository donorProfileRepository;

    public DonorDashboardController(
            UserRepository userRepository,
            DonorProfileRepository donorProfileRepository) {
        this.userRepository = userRepository;
        this.donorProfileRepository = donorProfileRepository;
    }

    @GetMapping("/donor/dashboard")
    public String donorDashboard(
            Authentication authentication,
            Model model) {
                
        System.out.println("LOGGED IN EMAIL: " + authentication.getName());
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        DonorProfile donor = donorProfileRepository
                .findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Donor profile not found"));

        model.addAttribute("user", user);
        model.addAttribute("donor", donor);

        return "donor-dashboard";
    }
}



package com.bloodmatch.blooddonor.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.repository.UserRepository;
import com.bloodmatch.blooddonor.service.DonorService;

@Controller
public class DonorNotificationActionController {

    private final UserRepository userRepository;
    private final DonorService donorService;

    public DonorNotificationActionController(
            UserRepository userRepository,
            DonorService donorService) {
        this.userRepository = userRepository;
        this.donorService = donorService;
    }

    @PostMapping("/donor/notifications/{id}/accept")
    public String accept(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            User user = userRepository.findByEmail(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String message = donorService.acceptRequest(id, user.getId());
            redirectAttributes.addFlashAttribute("successMessage", message);

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/donor/notifications";
    }

    @PostMapping("/donor/notifications/{id}/decline")
    public String decline(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            User user = userRepository.findByEmail(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String message = donorService.declineRequest(id, user.getId());
            redirectAttributes.addFlashAttribute("successMessage", message);

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/donor/notifications";
    }
}


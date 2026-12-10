
package com.bloodmatch.blooddonor.controller;

import com.bloodmatch.blooddonor.dto.BloodRequestForm;
import com.bloodmatch.blooddonor.enums.BloodGroup;
import com.bloodmatch.blooddonor.service.BloodRequestService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BloodRequestController {

    private final BloodRequestService bloodRequestService;

    public BloodRequestController(
            BloodRequestService bloodRequestService) {
        this.bloodRequestService = bloodRequestService;
    }

    @GetMapping("/blood-request")
    public String showRequestForm(Model model) {

        model.addAttribute("bloodRequest", new BloodRequestForm());
        model.addAttribute("bloodGroups", BloodGroup.values());

        return "blood-request";
    }

    @PostMapping("/blood-request")
    public String submitRequest(
            @Valid @ModelAttribute("bloodRequest") BloodRequestForm form,
            BindingResult result,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("bloodGroups", BloodGroup.values());
            return "blood-request";
        }

        try {
            bloodRequestService.createRequest(
                    authentication.getName(), form);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Your blood request has been submitted successfully!");

            return "redirect:/requester/dashboard";

        } catch (RuntimeException exception) {
            model.addAttribute("bloodGroups", BloodGroup.values());
            model.addAttribute("errorMessage", exception.getMessage());
            return "blood-request";
        }
    }
}

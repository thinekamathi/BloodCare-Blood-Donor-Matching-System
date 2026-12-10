
package com.bloodmatch.blooddonor.controller;

import com.bloodmatch.blooddonor.dto.DonorRegistrationRequest;
import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.repository.UserRepository;
import com.bloodmatch.blooddonor.service.DonorProfileService;

import jakarta.validation.Valid;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.BindingResult;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DonorPageController {

    private final DonorProfileService donorProfileService;
    private final UserRepository userRepository;
    private final UserDetailsService userDetailsService;

    public DonorPageController(
            DonorProfileService donorProfileService,
            UserRepository userRepository,
            UserDetailsService userDetailsService) {

        this.donorProfileService = donorProfileService;
        this.userRepository = userRepository;
        this.userDetailsService = userDetailsService;
    }

    @GetMapping("/donor/register")
    public String donorRegistrationPage(
            Authentication authentication, Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        DonorRegistrationRequest request = new DonorRegistrationRequest();
        request.setName(user.getName());
        request.setEmail(user.getEmail());
        request.setPhone(user.getPhone());

        model.addAttribute("donorRequest", request);

        return "donor-register";
    }

    @PostMapping("/donor/register")
    public String registerDonor(
            @Valid @ModelAttribute("donorRequest")
            DonorRegistrationRequest request,
            BindingResult result,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) {

        if (result.hasErrors()) {
            return "donor-register";
        }

        try {
            donorProfileService.registerDonor(
                    authentication.getName(), request);

            // Load account using the updated email
            UserDetails userDetails =
                    userDetailsService.loadUserByUsername(request.getEmail());

            // Create a new authenticated session
            Authentication newAuthentication =
                    UsernamePasswordAuthenticationToken.authenticated(
                            userDetails,
                            null,
                            userDetails.getAuthorities()
                    );

            SecurityContext context =
                    SecurityContextHolder.createEmptyContext();

            context.setAuthentication(newAuthentication);
            SecurityContextHolder.setContext(context);

            // Save updated authentication in the session
            new HttpSessionSecurityContextRepository()
                    .saveContext(context, httpRequest, httpResponse);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Donor registration completed successfully!");

            return "redirect:/dashboard";

        } catch (RuntimeException exception) {
            model.addAttribute("errorMessage", exception.getMessage());
            return "donor-register";
        }
    }
}

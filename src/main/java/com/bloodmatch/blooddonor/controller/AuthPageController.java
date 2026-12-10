
package com.bloodmatch.blooddonor.controller;

import com.bloodmatch.blooddonor.dto.RegisterRequest;
import com.bloodmatch.blooddonor.service.AuthService;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthPageController {

    private final AuthService authService;

    public AuthPageController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("registerRequest")
            RegisterRequest request,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "register";
        }

        try {
            authService.register(request);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Account created successfully! Please login."
            );

            return "redirect:/login";

        } catch (RuntimeException exception) {

            model.addAttribute("errorMessage", exception.getMessage());

            return "register";
        }
    }
}

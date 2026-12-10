
package com.bloodmatch.blooddonor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {

        if (authentication != null &&
                authentication.isAuthenticated() &&
                !"anonymousUser".equals(authentication.getPrincipal())) {

            model.addAttribute("loggedIn", true);
            model.addAttribute("userEmail", authentication.getName());

        } else {
            model.addAttribute("loggedIn", false);
        }

        return "index";
    }
}

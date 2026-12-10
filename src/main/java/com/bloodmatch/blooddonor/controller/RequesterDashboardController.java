
package com.bloodmatch.blooddonor.controller;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bloodmatch.blooddonor.entity.BloodRequest;
import com.bloodmatch.blooddonor.entity.DonorNotification;
import com.bloodmatch.blooddonor.entity.User;
import com.bloodmatch.blooddonor.enums.RequestStatus;
import com.bloodmatch.blooddonor.repository.BloodRequestRepository;
import com.bloodmatch.blooddonor.repository.DonorNotificationRepository;
import com.bloodmatch.blooddonor.repository.UserRepository;

@Controller
public class RequesterDashboardController {

    private final UserRepository userRepository;
    private final BloodRequestRepository bloodRequestRepository;
    private final DonorNotificationRepository notificationRepository;

    public RequesterDashboardController(
            UserRepository userRepository,
            BloodRequestRepository bloodRequestRepository,
            DonorNotificationRepository notificationRepository) {

        this.userRepository = userRepository;
        this.bloodRequestRepository = bloodRequestRepository;
        this.notificationRepository = notificationRepository;
    }

    @GetMapping("/requester/dashboard")
    public String requesterDashboard(
            Authentication authentication,
            Model model) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        List<BloodRequest> requests =
        bloodRequestRepository.findByUserIdOrderByCreatedAtDesc(user.getId());

        Map<Long, List<DonorNotification>> acceptedDonors = new HashMap<>();

        for (BloodRequest request : requests) {

        if (request.getStatus() != RequestStatus.CANCELLED) {

        List<DonorNotification> donors =
                notificationRepository.findByBloodRequestIdAndAcceptedTrue(request.getId());

        acceptedDonors.put(request.getId(), donors);
    }
}

        model.addAttribute("user", user);
        model.addAttribute("requests", requests);
        model.addAttribute("acceptedDonors", acceptedDonors);
        return "requester-dashboard";
    }

    @PostMapping("/requester/cancel/{id}")
    @Transactional
    public String cancelRequest(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        BloodRequest request = bloodRequestRepository.findById(id)
                .orElse(null);

        if (request == null ||
                request.getUser() == null ||
                !request.getUser().getId().equals(user.getId())) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Blood request not found.");

            return "redirect:/requester/dashboard";
        }

        if (request.getStatus() != RequestStatus.OPEN &&
                request.getStatus() != RequestStatus.PARTIALLY_ACCEPTED) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "This request cannot be cancelled.");

            return "redirect:/requester/dashboard";
        }

        request.setStatus(RequestStatus.CANCELLED);
        bloodRequestRepository.save(request);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Your blood request has been cancelled.");

        return "redirect:/requester/dashboard";
    }
}

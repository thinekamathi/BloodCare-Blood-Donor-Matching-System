package com.bloodmatch.blooddonor.service;

import com.bloodmatch.blooddonor.entity.DonorProfile;
import com.bloodmatch.blooddonor.enums.BloodGroup;
import com.bloodmatch.blooddonor.repository.DonorProfileRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchingService {

    private final DonorProfileRepository donorRepository;

    private static final double MAX_DISTANCE_KM = 20.0;

    public MatchingService(DonorProfileRepository donorRepository) {
        this.donorRepository = donorRepository;
    }

    public List<DonorProfile> findNearbyDonors(
            BloodGroup recipientBloodGroup,
            double requestLatitude,
            double requestLongitude) {

        LocalDate eligibleDate = LocalDate.now().minusDays(90);

        return donorRepository.findByAvailableTrue()
                .stream()

                // Blood group compatibility
                .filter(donor ->
                        isCompatible(donor.getBloodGroup(), recipientBloodGroup))

                // Donation eligibility
                .filter(donor ->
                        donor.getLastDonationDate() == null ||
                        !donor.getLastDonationDate().isAfter(eligibleDate))

                // Location must be available
                .filter(donor ->
                        donor.getLatitude() != null &&
                        donor.getLongitude() != null)

                // Within 20 km
                .filter(donor ->
                        calculateDistance(
                                requestLatitude,
                                requestLongitude,
                                donor.getLatitude(),
                                donor.getLongitude()
                        ) <= MAX_DISTANCE_KM)

                // Nearest donors first
                .sorted(Comparator.comparingDouble(donor ->
                        calculateDistance(
                                requestLatitude,
                                requestLongitude,
                                donor.getLatitude(),
                                donor.getLongitude()
                        )))

                // Select maximum 3 donors
                .limit(3)

                .collect(Collectors.toList());
    }

    private boolean isCompatible(
            BloodGroup donorGroup,
            BloodGroup recipientGroup) {

        if (donorGroup == null || recipientGroup == null) {
            return false;
        }

        Map<BloodGroup, Set<BloodGroup>> compatibility = new HashMap<>();

        compatibility.put(BloodGroup.O_NEGATIVE,
                EnumSet.allOf(BloodGroup.class));

        compatibility.put(BloodGroup.O_POSITIVE,
                EnumSet.of(
                        BloodGroup.O_POSITIVE,
                        BloodGroup.A_POSITIVE,
                        BloodGroup.B_POSITIVE,
                        BloodGroup.AB_POSITIVE
                ));

        compatibility.put(BloodGroup.A_NEGATIVE,
                EnumSet.of(
                        BloodGroup.A_NEGATIVE,
                        BloodGroup.A_POSITIVE,
                        BloodGroup.AB_NEGATIVE,
                        BloodGroup.AB_POSITIVE
                ));

        compatibility.put(BloodGroup.A_POSITIVE,
                EnumSet.of(
                        BloodGroup.A_POSITIVE,
                        BloodGroup.AB_POSITIVE
                ));

        compatibility.put(BloodGroup.B_NEGATIVE,
                EnumSet.of(
                        BloodGroup.B_NEGATIVE,
                        BloodGroup.B_POSITIVE,
                        BloodGroup.AB_NEGATIVE,
                        BloodGroup.AB_POSITIVE
                ));

        compatibility.put(BloodGroup.B_POSITIVE,
                EnumSet.of(
                        BloodGroup.B_POSITIVE,
                        BloodGroup.AB_POSITIVE
                ));

        compatibility.put(BloodGroup.AB_NEGATIVE,
                EnumSet.of(
                        BloodGroup.AB_NEGATIVE,
                        BloodGroup.AB_POSITIVE
                ));

        compatibility.put(BloodGroup.AB_POSITIVE,
                EnumSet.of(BloodGroup.AB_POSITIVE));

        return compatibility.get(donorGroup).contains(recipientGroup);
    }

    private double calculateDistance(
            double lat1,
            double lon1,
            double lat2,
            double lon2) {

        final int EARTH_RADIUS_KM = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2)
                * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }
}
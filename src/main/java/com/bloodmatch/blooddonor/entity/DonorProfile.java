
package com.bloodmatch.blooddonor.entity;

import com.bloodmatch.blooddonor.enums.BloodGroup;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "donor_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DonorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    // Donor location details
    private String address;

    private String area;

    private String city;

    private String district;

    private String state;

    private String pincode;

    // Automatically retrieved from map
    private Double latitude;

    private Double longitude;

    private LocalDate lastDonationDate;

    private boolean available = true;
}

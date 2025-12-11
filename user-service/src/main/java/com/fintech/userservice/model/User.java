package com.fintech.userservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a User in the FinTech platform.
 * <p>
 * This entity maps to the 'users' table in the database and contains
 * personal information as well as the internal credit score used
 * for risk analysis.
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    /**
     * Unique identifier for the user.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * User's first name.
     */
    @Column(name = "first_name", nullable = false)
    private String firstName;

    /**
     * User's last name.
     */
    @Column(name = "last_name", nullable = false)
    private String lastName;

    /**
     * User's email address.
     * Must be unique within the system.
     */
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    /**
     * User's phone number.
     * Used for contact and verification.
     */
    @Column(name = "phone")
    private String phone;

    /**
     * Internal Credit Score.
     * <p>
     * A score calculated based on internal history and user behavior.
     * Range: 0 - 850 (typically).
     * This score contributes to the final risk assessment.
     * </p>
     */
    @Column(name = "internal_credit_score")
    private Integer internalCreditScore;
}

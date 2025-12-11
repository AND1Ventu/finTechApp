package com.fintech.riskengine.model;

import lombok.Data;

/**
 * DTO representing a request for risk scoring.
 * <p>
 * Contains all necessary data points to evaluate the credit risk of a user/loan application.
 * </p>
 */
@Data
public class RiskScoreRequest {
    /**
     * ID of the user requesting the loan.
     */
    private String userId;

    /**
     * Amount of the loan requested.
     */
    private Double loanAmount;

    /**
     * Purpose of the loan (e.g., "MORTGAGE", "PERSONAL").
     */
    private String loanPurpose;

    /**
     * Annual income of the applicant.
     */
    private Double annualIncome;

    /**
     * Length of employment in years.
     */
    private Integer employmentLength;

    /**
     * Debt-to-Income ratio (0.0 to 1.0).
     */
    private Double debtToIncome;

    /**
     * Client's IP address for fraud checks.
     */
    private String clientIp;

    /**
     * Client's email address for fraud checks.
     */
    private String clientEmail;
}

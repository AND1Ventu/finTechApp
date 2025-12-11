package com.fintech.riskengine.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * DTO representing the response of a risk assessment.
 */
@Data
@Builder
public class RiskScoreResponse {
    
    /**
     * Aggregated Risk Score (0-100).
     * Higher means lower risk (typically), or custom scale logic.
     * Requirements say: "RiskScore: 68", "RiskLevel: MEDIUM".
     * Let's assume 0-100 where 100 is best (safe), or 0-100 where 100 is high risk?
     * Usually Credit Score is "Higher is Better".
     */
    private Integer riskScore;

    /**
     * Risk Level classification (LOW, MEDIUM, HIGH).
     */
    private String riskLevel;

    /**
     * Result of fraud check.
     */
    private boolean fraudCheckPassed;

    /**
     * Internal User Credit Score fetched from User Service.
     */
    private Integer internalScore;

    /**
     * Details of the ML Prediction.
     */
    private MLPrediction mlPrediction;

    /**
     * Explanation codes for the decision.
     */
    private List<ReasonCode> reasonCodes;

    /**
     * Final recommendation (APPROVE, MANUAL_REVIEW, REJECT).
     */
    private String recommendation;

    @Data
    @Builder
    public static class MLPrediction {
        /**
         * Probability of default (0.0 - 1.0).
         */
        private Double defaultProbability;
        
        /**
         * Confidence of the model.
         */
        private Double confidence;
        
        /**
         * Version of the model used.
         */
        private String modelVersion;
    }

    @Data
    @Builder
    public static class ReasonCode {
        /**
         * Code identifier (e.g., "R001").
         */
        private String code;
        
        /**
         * Human-readable description.
         */
        private String description;
        
        /**
         * Impact on score (negative or positive).
         */
        private Integer impact;
    }
}

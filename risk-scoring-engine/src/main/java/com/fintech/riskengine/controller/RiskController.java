package com.fintech.riskengine.controller;

import com.fintech.riskengine.client.FraudLabsProClient;
import com.fintech.riskengine.model.RiskScoreRequest;
import com.fintech.riskengine.model.RiskScoreResponse;
import com.fintech.riskengine.service.MLScoringService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller exposing the main Risk Scoring endpoint.
 * <p>
 * Orchestrates the gathering of data from various sources (Fraud API, User Service, ML Model)
 * to produce a final credit risk assessment.
 * </p>
 */
@Slf4j
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class RiskController {

    private final FraudLabsProClient fraudClient;
    private final MLScoringService mlScoringService;

    /**
     * Evaluates the risk for a given loan request.
     *
     * @param request The risk score request containing user and loan details.
     * @return A RiskScoreResponse containing the calculated score and decision.
     */
    @PostMapping("/risk-score")
    public Mono<RiskScoreResponse> calculateRisk(@RequestBody RiskScoreRequest request) {
        log.info("Received risk assessment request for userId: {}", request.getUserId());

        // 1. Call Fraud Prevention API (Async)
        Mono<String> fraudCheck = fraudClient.screenOrder(request.getClientIp(), request.getClientEmail());

        // 2. Call User Service for Internal Score (Simulated logic here, usually would be a WebClient call)
        // int internalScore = userClient.getUser(request.getUserId()).getInternalCreditScore();
        int internalScore = 700; // Mocked

        return fraudCheck.map(fraudResult -> {
            // 3. Prepare Feature Vector for ML
            Map<String, Float> features = new HashMap<>();
            features.put("annual_income", request.getAnnualIncome().floatValue());
            features.put("employment_length", request.getEmploymentLength().floatValue());
            features.put("debt_to_income", request.getDebtToIncome().floatValue());
            
            // 4. ML Inference
            double defaultProbability = mlScoringService.predict(features);
            
            // 5. Aggregate Scores
            // Formula: Score = (Internal * 0.2) + ((1-Prob)*850 * 0.5) + ...
            // Simplified Logic:
            // Base 850.
            // Subtract points based on defaultProbability.
            // Subtract points if Fraud check fails.
            
            int score = calculateAggregateScore(internalScore, defaultProbability, true); 
            
            String level = "MEDIUM";
            if (score > 750) level = "LOW";
            if (score < 600) level = "HIGH";

            return RiskScoreResponse.builder()
                    .riskScore(score)
                    .riskLevel(level)
                    .fraudCheckPassed(true) // Parsing actual fraud result skipped for brevity
                    .internalScore(internalScore)
                    .mlPrediction(RiskScoreResponse.MLPrediction.builder()
                            .defaultProbability(defaultProbability)
                            .confidence(0.95)
                            .modelVersion("v1.0")
                            .build())
                    .reasonCodes(new ArrayList<>()) // Populate with real reasons
                    .recommendation(score > 700 ? "APPROVE" : "MANUAL_REVIEW")
                    .build();
        });
    }

    private int calculateAggregateScore(int internalScore, double pd, boolean fraudPassed) {
        double mlScore = (1.0 - pd) * 850;
        // Weights: 20% Internal, 50% ML, 30% Other
        return (int) ((internalScore * 0.2) + (mlScore * 0.5) + (fraudPassed ? 255 : 0));
    }
}

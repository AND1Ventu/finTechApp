package com.fintech.riskengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Risk Scoring Engine.
 * <p>
 * This microservice orchestrates credit risk assessment by combining:
 * <ul>
 *   <li>Internal User Data (User Service)</li>
 *   <li>Fraud Detection (FraudLabsPro API)</li>
 *   <li>Machine Learning Predictions (ONNX Runtime)</li>
 * </ul>
 * </p>
 */
@SpringBootApplication
public class RiskEngineApplication {

    /**
     * Main method to start the Risk Engine application.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(RiskEngineApplication.class, args);
    }

}

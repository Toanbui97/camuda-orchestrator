package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Enhanced delegates with error simulation
@Component("enhancedProcessPaymentDelegate")
public class EnhancedProcessPaymentDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(EnhancedProcessPaymentDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        Double amount = (Double) execution.getVariable("amount");

        logger.info("Processing payment for order: {} with amount: ${}", orderId, amount);

        // Simulate processing time
        Thread.sleep(1000);

        // Simulate different failure scenarios
        double random = Math.random();
        if (random < 0.1) { // 10% chance of technical error
            logger.error("Payment processing technical error for order: {}", orderId);
            throw new RuntimeException("Payment gateway timeout");
        } else if (random < 0.2) { // 10% chance of business error
            execution.setVariable("paymentSuccessful", false);
            execution.setVariable("paymentError", "Insufficient funds");
            logger.warn("Payment failed for order: {} - Insufficient funds", orderId);
        } else { // 80% success
            execution.setVariable("paymentSuccessful", true);
            execution.setVariable("paymentId", "PAY_" + System.currentTimeMillis());
            logger.info("Payment successful for order: {}", orderId);
        }
    }
}
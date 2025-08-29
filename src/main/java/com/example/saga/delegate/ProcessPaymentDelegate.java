package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("processPaymentDelegate")
public class ProcessPaymentDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(ProcessPaymentDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        Double amount = (Double) execution.getVariable("amount");

        logger.info("Processing payment for order: {} with amount: ${}", orderId, amount);

        // Simulate payment processing
        Thread.sleep(1000); // Simulate processing time

        // Simulate payment success/failure (90% success rate)
        boolean paymentSuccess = Math.random() > 0.1;

        execution.setVariable("paymentSuccessful", paymentSuccess);

        if (paymentSuccess) {
            logger.info("Payment successful for order: {}", orderId);
            execution.setVariable("paymentId", "PAY_" + System.currentTimeMillis());
        } else {
            logger.error("Payment failed for order: {}", orderId);
        }
    }
}
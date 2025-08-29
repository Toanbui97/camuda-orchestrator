package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("enhancedShipOrderDelegate")
public class EnhancedShipOrderDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(EnhancedShipOrderDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        String paymentId = (String) execution.getVariable("paymentId");

        logger.info("Shipping order: {} with payment: {}", orderId, paymentId);

        // Simulate processing time
        Thread.sleep(500);

        // Simulate shipping failure (5% chance)
        logger.error("Shipping failed for order: {}", orderId);
        throw new BpmnError("SHIP_ERROR", "Shipping failed for order " + orderId);
//        if (Math.random() < 0.05) {
//            logger.error("Shipping failed for order: {}", orderId);
//            throw new RuntimeException("Shipping service unavailable");
//        }

//        execution.setVariable("trackingNumber", "TRACK_" + System.currentTimeMillis());
//        execution.setVariable("orderStatus", "SHIPPED");

//        logger.info("Order {} shipped successfully", orderId);
    }
}
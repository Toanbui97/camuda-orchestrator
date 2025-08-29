package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("shipOrderDelegate")
public class ShipOrderDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(ShipOrderDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        String paymentId = (String) execution.getVariable("paymentId");

        logger.info("Shipping order: {} with payment: {}", orderId, paymentId);

        // Simulate shipping process
        Thread.sleep(500);

        execution.setVariable("trackingNumber", "TRACK_" + System.currentTimeMillis());
        execution.setVariable("orderStatus", "SHIPPED");

        logger.info("Order {} shipped successfully", orderId);
    }
}
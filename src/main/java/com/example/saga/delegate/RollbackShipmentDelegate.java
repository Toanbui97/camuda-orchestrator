package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("rollbackShipmentDelegate")
public class RollbackShipmentDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(RollbackShipmentDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        String trackingNumber = (String) execution.getVariable("trackingNumber");

        logger.info("Cancelling shipment for order: {} with tracking: {}", orderId, trackingNumber);

        // Simulate shipment cancellation
        Thread.sleep(300);

        execution.setVariable("shipmentCancelled", true);
        execution.setVariable("orderStatus", "SHIPMENT_CANCELLED");

        logger.info("Shipment cancelled for order: {}", orderId);
    }
}
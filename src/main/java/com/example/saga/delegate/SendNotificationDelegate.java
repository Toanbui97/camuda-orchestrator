package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("sendNotificationDelegate")
public class SendNotificationDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(SendNotificationDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        String orderStatus = (String) execution.getVariable("orderStatus");
        String customerEmail = (String) execution.getVariable("customerEmail");

        logger.info("Sending notification for order: {} with status: {} to: {}",
                orderId, orderStatus, customerEmail);

        // Simulate email notification
        Thread.sleep(300);

        logger.info("Notification sent successfully");
    }
}
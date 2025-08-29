package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("errorHandlerDelegate")
public class ErrorHandlerDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(ErrorHandlerDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        String errorMessage = (String) execution.getVariable("errorMessage");
        String currentActivity = execution.getCurrentActivityId();

        logger.error("Error occurred in order: {} at activity: {} - Error: {}",
                orderId, currentActivity, errorMessage);

        // Log error details for monitoring
        execution.setVariable("orderStatus", "ERROR");
        execution.setVariable("errorTimestamp", System.currentTimeMillis());
        execution.setVariable("failedActivity", currentActivity);

        logger.info("Error handling completed for order: {}", orderId);
    }
}
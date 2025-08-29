package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("validateOrderDelegate")
public class ValidateOrderDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(ValidateOrderDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        // Get process variables
        String orderId = (String) execution.getVariable("orderId");
        Integer quantity = (Integer) execution.getVariable("quantity");
        Double amount = (Double) execution.getVariable("amount");

        logger.info("Validating order: {} with quantity: {} and amount: {}", orderId, quantity, amount);

        // Business logic for order validation
        boolean isValid = quantity > 0 && amount > 0;

        // Set process variable for gateway decision
        execution.setVariable("orderValid", isValid);

        if (isValid) {
            logger.info("Order {} is valid", orderId);
        } else {
            logger.warn("Order {} is invalid", orderId);
        }
    }
}
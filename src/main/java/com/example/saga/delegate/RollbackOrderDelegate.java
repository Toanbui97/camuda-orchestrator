package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("rollbackOrderDelegate")
public class RollbackOrderDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(RollbackOrderDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");

        logger.info("Rolling back order: {}", orderId);

        // Simulate order rollback (inventory release, etc.)
        Thread.sleep(200);

        execution.setVariable("orderRolledBack", true);
        execution.setVariable("orderStatus", "CANCELLED");

        logger.info("Order rollback completed for order: {}", orderId);
    }
}
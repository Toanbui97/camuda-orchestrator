package com.example.saga.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("rollbackPaymentDelegate")
public class RollbackPaymentDelegate implements JavaDelegate {
    private static final Logger logger = LoggerFactory.getLogger(RollbackPaymentDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String orderId = (String) execution.getVariable("orderId");
        String paymentId = (String) execution.getVariable("paymentId");

        logger.info("Rolling back payment for order: {} with paymentId: {}", orderId, paymentId);

        // Simulate payment rollback/refund
        Thread.sleep(500);

        execution.setVariable("paymentRolledBack", true);
        execution.setVariable("refundId", "REFUND_" + System.currentTimeMillis());

        logger.info("Payment rollback completed for order: {}", orderId);
    }
}
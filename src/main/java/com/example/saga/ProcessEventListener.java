package com.example.saga;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ProcessEventListener implements ExecutionListener {
    private static final Logger logger = LoggerFactory.getLogger(ProcessEventListener.class);

    @Override
    public void notify(DelegateExecution execution) throws Exception {
        String eventName = execution.getEventName();
        String activityId = execution.getCurrentActivityId();
        String processInstanceId = execution.getProcessInstanceId();

        logger.info("Process Event - Instance: {}, Activity: {}, Event: {}",
                processInstanceId, activityId, eventName);

        // You can add custom logic here for process monitoring
        if ("end".equals(eventName)) {
            String orderStatus = (String) execution.getVariable("orderStatus");
            logger.info("Process completed with final status: {}", orderStatus);
        }
    }
}
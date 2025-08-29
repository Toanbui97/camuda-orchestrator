package com.example.saga;

import org.camunda.bpm.engine.RuntimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private RuntimeService runtimeService;

    @PostMapping("/process")
    public Map<String, Object> processOrder(@RequestBody OrderRequest request) {
        // Prepare process variables
        Map<String, Object> variables = new HashMap<>();
        variables.put("orderId", request.getOrderId());
        variables.put("quantity", request.getQuantity());
        variables.put("amount", request.getAmount());
        variables.put("customerEmail", request.getCustomerEmail());
        variables.put("orderStatus", "PROCESSING");

        // Start the process instance
        var processInstance = runtimeService.startProcessInstanceByKey(
                "orderProcessing",
                request.getOrderId(),
                variables
        );

        Map<String, Object> response = new HashMap<>();
        response.put("processInstanceId", processInstance.getId());
        response.put("orderId", request.getOrderId());
        response.put("status", "Process started successfully");

        return response;
    }

    // Request DTO
    public static class OrderRequest {
        private String orderId;
        private Integer quantity;
        private Double amount;
        private String customerEmail;

        // Getters and setters
        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getCustomerEmail() { return customerEmail; }
        public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    }
}
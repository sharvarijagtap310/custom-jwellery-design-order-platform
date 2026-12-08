
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CustomerPaymentHistoryResponse {

    private Long paymentId;
    private Long orderId;
    private String orderNumber;
    private BigDecimal amount;
    private String paymentMethod;
    private String transactionReference;
    private String notes;
    private LocalDateTime paymentDate;

    public CustomerPaymentHistoryResponse(
            Long paymentId,
            Long orderId,
            String orderNumber,
            BigDecimal amount,
            String paymentMethod,
            String transactionReference,
            String notes,
            LocalDateTime paymentDate) {

        this.paymentId = paymentId;
        this.orderId = orderId;
        this.orderNumber = orderNumber;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionReference = transactionReference;
        this.notes = notes;
        this.paymentDate = paymentDate;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
}

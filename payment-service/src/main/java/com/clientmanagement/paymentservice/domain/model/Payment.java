package com.clientmanagement.paymentservice.domain.model;

import com.clientmanagement.shared.common.BaseEntity;
import com.clientmanagement.paymentservice.domain.event.PaymentProcessedEvent;
import com.clientmanagement.paymentservice.domain.event.PaymentFailedEvent;
import com.clientmanagement.shared.event.DomainEvent;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Payment extends BaseEntity {
    private UUID reservationId;
    private UUID userId;
    private BigDecimal amount;
    private String currency;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private String transactionId;
    private String paymentGatewayResponse;
    private LocalDateTime processedAt;
    private String failureReason;
    
    private List<DomainEvent> domainEvents = new ArrayList<>();

    public Payment() {
        super();
        this.status = PaymentStatus.PENDING;
        this.currency = "USD";
    }

    public Payment(UUID reservationId, UUID userId, BigDecimal amount, PaymentMethod paymentMethod) {
        this();
        this.reservationId = reservationId;
        this.userId = userId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public void processSuccess(String transactionId, String gatewayResponse) {
        this.status = PaymentStatus.COMPLETED;
        this.transactionId = transactionId;
        this.paymentGatewayResponse = gatewayResponse;
        this.processedAt = LocalDateTime.now();
        updateTimestamp();
        
        this.domainEvents.add(new PaymentProcessedEvent(this.getId(), this));
    }

    public void processFailed(String failureReason) {
        this.status = PaymentStatus.FAILED;
        this.failureReason = failureReason;
        this.processedAt = LocalDateTime.now();
        updateTimestamp();
        
        this.domainEvents.add(new PaymentFailedEvent(this.getId(), this));
    }

    public List<DomainEvent> getDomainEvents() {
        return new ArrayList<>(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }

    // Getters and setters
    public UUID getReservationId() { return reservationId; }
    public void setReservationId(UUID reservationId) { this.reservationId = reservationId; }
    
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    
    public String getPaymentGatewayResponse() { return paymentGatewayResponse; }
    public void setPaymentGatewayResponse(String paymentGatewayResponse) { this.paymentGatewayResponse = paymentGatewayResponse; }
    
    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
    
    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }

    public enum PaymentMethod {
        CREDIT_CARD, DEBIT_CARD, PAYPAL, BANK_TRANSFER
    }

    public enum PaymentStatus {
        PENDING, PROCESSING, COMPLETED, FAILED, REFUNDED
    }
}
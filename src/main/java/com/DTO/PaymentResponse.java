package com.DTO;

import com.Enum.PaymentMethod;
import com.Enum.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponse {

    private Long paymentId;
    private BigDecimal amount;
    private PaymentStatus status;
    private String transactionId;
    private LocalDateTime paidAt;

    public PaymentResponse() {}

    public PaymentResponse(Long paymentId, BigDecimal amount,
                           PaymentStatus status, String transactionId,
                           LocalDateTime paidAt) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.status = status;
        this.transactionId = transactionId;
        this.paidAt = paidAt;
    }

    public PaymentResponse(Long id, BigDecimal amount, PaymentMethod paymentMethod, PaymentStatus paymentStatus, Object o, Object o1) {
    }

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
}

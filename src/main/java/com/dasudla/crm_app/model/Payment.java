package com.dasudla.crm_app.model;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {
    private Long id;
    private LocalDateTime paymentDate;
    private BigDecimal amount;
    private PaymentMethod method;
    private String reference;
    private SaleOrder saleOrder;

    public Payment() { }

    public Payment(Long id, LocalDateTime paymentDate, BigDecimal amount,
                   PaymentMethod method, String reference, SaleOrder saleOrder) {
        this.id = id;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.method = method;
        this.reference = reference;
        this.saleOrder = saleOrder;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public SaleOrder getSaleOrder() { return saleOrder; }
    public void setSaleOrder(SaleOrder saleOrder) { this.saleOrder = saleOrder; }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", paymentDate=" + paymentDate +
                ", amount=" + amount +
                ", method=" + method +
                ", reference='" + reference + '\'' +
                '}';
    }
}


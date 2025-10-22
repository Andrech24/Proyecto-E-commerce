package com.dasudla.crm_app.model;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class SaleOrder {
    private Long id;
    private String code;
    private LocalDateTime orderDate;
    private BigDecimal total;
    private OrderStatus status;
    private Customer customer;
    private Set<OrderLine> lines = new HashSet<>();
    private Set<Payment> payments = new HashSet<>();

    public SaleOrder() { }

    public SaleOrder(Long id, String code, LocalDateTime orderDate, BigDecimal total,
                     OrderStatus status, Customer customer) {
        this.id = id;
        this.code = code;
        this.orderDate = orderDate;
        this.total = total;
        this.status = status;
        this.customer = customer;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Set<OrderLine> getLines() { return lines; }
    public void setLines(Set<OrderLine> lines) { this.lines = lines; }

    public Set<Payment> getPayments() { return payments; }
    public void setPayments(Set<Payment> payments) { this.payments = payments; }

    @Override
    public String toString() {
        return "SaleOrder{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", orderDate=" + orderDate +
                ", total=" + total +
                ", status=" + status +
                ", customer=" + (customer != null ? customer.getCustomerCode() : null) +
                '}';
    }
}


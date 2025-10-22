package com.dasudla.crm_app.model;


import java.math.BigDecimal;

public class OrderLine {
    private Long id;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subTotal;
    private Product product;
    private SaleOrder saleOrder;

    public OrderLine() { }

    public OrderLine(Long id, Integer quantity, BigDecimal unitPrice,
                     BigDecimal subTotal, Product product, SaleOrder saleOrder) {
        this.id = id;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subTotal = subTotal;
        this.product = product;
        this.saleOrder = saleOrder;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getSubTotal() { return subTotal; }
    public void setSubTotal(BigDecimal subTotal) { this.subTotal = subTotal; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public SaleOrder getSaleOrder() { return saleOrder; }
    public void setSaleOrder(SaleOrder saleOrder) { this.saleOrder = saleOrder; }

    @Override
    public String toString() {
        return "OrderLine{" +
                "id=" + id +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", subTotal=" + subTotal +
                ", product=" + (product != null ? product.getSku() : null) +
                '}';
    }
}


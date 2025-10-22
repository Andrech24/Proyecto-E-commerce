package com.dasudla.crm_app.model;


import java.util.HashSet;
import java.util.Set;

public class Customer extends Person {
    private String customerCode;
    private String taxId;
    private TaxIdType taxIdType;
    private CustomerType customerType;
    private Set<SaleOrder> saleOrders = new HashSet<>();

    public Customer() { }

    public Customer(Long id, String name, String email, String phone, String address,
                    String customerCode, String taxId, TaxIdType taxIdType, CustomerType customerType) {
        super(id, name, email, phone, address);
        this.customerCode = customerCode;
        this.taxId = taxId;
        this.taxIdType = taxIdType;
        this.customerType = customerType;
    }

    public String getCustomerCode() { return customerCode; }
    public void setCustomerCode(String customerCode) { this.customerCode = customerCode; }

    public String getTaxId() { return taxId; }
    public void setTaxId(String taxId) { this.taxId = taxId; }

    public TaxIdType getTaxIdType() { return taxIdType; }
    public void setTaxIdType(TaxIdType taxIdType) { this.taxIdType = taxIdType; }

    public CustomerType getCustomerType() { return customerType; }
    public void setCustomerType(CustomerType customerType) { this.customerType = customerType; }

    public Set<SaleOrder> getSaleOrders() { return saleOrders; }
    public void setSaleOrders(Set<SaleOrder> saleOrders) { this.saleOrders = saleOrders; }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", customerCode='" + customerCode + '\'' +
                ", taxId='" + taxId + '\'' +
                ", taxIdType=" + taxIdType +
                ", customerType=" + customerType +
                '}';
    }
}


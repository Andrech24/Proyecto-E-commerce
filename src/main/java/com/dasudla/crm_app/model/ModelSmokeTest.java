package com.dasudla.crm_app.model;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ModelSmokeTest {
    public static void main(String[] args) {
        Customer c = new Customer(1L, "Kevin Chicaiza", "kevin@example.com", "0999999999", "Quito",
                "CUST-001", "1712345678", TaxIdType.NATIONAL_ID, CustomerType.INDIVIDUAL);

        Product p = new Product(10L, "SKU-ABC", "Camiseta KC", "Camiseta deportiva",
                new BigDecimal("19.99"), 50, true);

        SaleOrder so = new SaleOrder(100L, "SO-2025-0001", LocalDateTime.now(),
                new BigDecimal("19.99"), OrderStatus.NEW, c);

        OrderLine line = new OrderLine(1000L, 1, p.getPrice(), p.getPrice(), p, so);
        so.getLines().add(line);
        c.getSaleOrders().add(so);

        Payment pay = new Payment(77L, LocalDateTime.now(), new BigDecimal("19.99"),
                PaymentMethod.CARD, "TRX-123", so);
        so.getPayments().add(pay);

        System.out.println(c);
        System.out.println(p);
        System.out.println(so);
        System.out.println(line);
        System.out.println(pay);
    }
}


package com.pluralsight.items;

import com.pluralsight.order.OrderItem;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


public class Drink implements OrderItem {
    private String size;
    private String flavor;
    private static final Map<String, BigDecimal> price = new HashMap<>();

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
        price.put("Small", new BigDecimal("2.00"));
        price.put("Medium", new BigDecimal("2.50"));
        price.put("Large", new BigDecimal("3.00"));

    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = price.get(size);

        if (total == null) {
            throw new IllegalArgumentException(
                    "Invalid size "
            );
        }
        return total;
    }
    @Override
    public String getDescription(){
        return size + " " + flavor;
    }
}
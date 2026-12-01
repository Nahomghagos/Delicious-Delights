package com.pluralsight.items;

import com.pluralsight.order.OrderItem;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


public class Drink implements OrderItem {
    private String size;
    private String flavor;
    private final Map<String, BigDecimal> price = Map.of(
            "Small", new BigDecimal("2.00"),
        "Medium", new BigDecimal("2.50"),
        "Large", new BigDecimal("3.00")
);

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;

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
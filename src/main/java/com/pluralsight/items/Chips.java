package com.pluralsight.items;

import com.pluralsight.order.OrderItem;

import java.math.BigDecimal;

public class Chips implements OrderItem {
    private String type;

    public Chips(String type) {
        this.type = type;
    }


    @Override
    public BigDecimal getPrice() {
        return null;
    }

    @Override
    public String getDescription() {
        return "";
    }
}

package com.pluralsight.items;

import com.pluralsight.order.OrderItem;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Sandwich implements OrderItem {
    private String bread;
    private String size;
    private boolean toasted;
    private List<Topping> toppings = new ArrayList<>();
    private final Map<String, BigDecimal> basePrices = Map.of(
            "4", new BigDecimal("5.50"),
            "8", new BigDecimal("7.00"),
        "12", new BigDecimal("8.50")
    );

    public Sandwich(String bread, String size, boolean toasted) {
        this.bread = bread;
        this.size = size;
        this.toasted = toasted;

    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public boolean isToasted() {
        return toasted;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = basePrices.get(size);

        if (total == null) {
            throw new IllegalArgumentException(
                    "Invalid size "
            );
        }

            for (Topping topping : toppings) {
                total = total.add(topping.getPrice(size));
            }
            return total;
    }
    @Override
    public String getDescription() {
        String description = bread + " " + size + " Inch" + (toasted ? ", toasted" : "");

        for (Topping topping : toppings) {
            description += ", " + topping.getDescription();
        }

        return description;
    }

}


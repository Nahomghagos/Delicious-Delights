package com.pluralsight.toppings.extoppings;

import com.pluralsight.toppings.PremiumTopping;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Cheese extends PremiumTopping {

    private final Map<String, BigDecimal> price = new HashMap<>();

    public Cheese(boolean extraPortion, String name) {
        super(extraPortion, name);
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal total = BigDecimal.ZERO;
        if (isExtraPortion()) {
            total = price.put("4", new BigDecimal("0.30"));
            price.put("8", new BigDecimal("0.60"));
            price.put("12", new BigDecimal("o.90"));
        }
        if (total == null) {
            throw new IllegalArgumentException(
                    "Invalid size "
            );
        }
        return total;
    }
}
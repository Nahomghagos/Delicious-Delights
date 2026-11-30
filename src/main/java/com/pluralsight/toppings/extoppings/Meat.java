package com.pluralsight.toppings.extoppings;

import com.pluralsight.toppings.PremiumTopping;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Meat extends PremiumTopping {
    private final Map<String, BigDecimal> price = new HashMap<>();

    public Meat(boolean extraPortion,String name) {
        super(extraPortion, name);
    }
    @Override
    public BigDecimal getPrice(String size){
        BigDecimal total = BigDecimal.ZERO;
        if(isExtraPortion()) {
            total = price.put("4", new BigDecimal("0.50"));
            price.put("8", new BigDecimal("1.00"));
            price.put("12", new BigDecimal("1.50"));

        }
        if (total == null){
            throw new IllegalArgumentException(
                    "Invalid size "
            );
        }
        return total;
    }
}

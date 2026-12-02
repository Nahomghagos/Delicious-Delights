package com.pluralsight.toppings;

import java.math.BigDecimal;
import java.util.Map;

public class PremiumTopping extends Topping{
    private boolean extraPortion;
    private String name;

    public String getName() {
        return name;
    }

    private final Map<String, BigDecimal> price = Map.of(
            "4", new BigDecimal("1.00"),
            "8", new BigDecimal("2.00"),
            "12", new BigDecimal("3.00")
    );

    public PremiumTopping(boolean extraPortion, String name) {
        super(name);
        this.extraPortion = extraPortion;
        this.name = name;
    }

    public boolean isExtraPortion() {
        return extraPortion;
    }

    public void setExtraPortion(boolean extraPortion) {
        this.extraPortion = extraPortion;
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal total = price.get(size);

        if(total == null){
            throw new IllegalArgumentException();
        }
        return total;
    }
}

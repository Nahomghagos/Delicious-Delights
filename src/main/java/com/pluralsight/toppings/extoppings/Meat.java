package com.pluralsight.toppings.extoppings;

import com.pluralsight.toppings.PremiumTopping;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Meat extends PremiumTopping {
    private final Map<String, BigDecimal> price = Map.of(
            "4", new BigDecimal("0.50"),
        "8", new BigDecimal("1.00"),
        "12", new BigDecimal("1.50")
            );


    public Meat(boolean extraPortion,String name) {
        super(extraPortion, name);
    }
    @Override
    public BigDecimal getPrice(String size){


        BigDecimal total = price.get(size);

        if (total == null){
            throw new IllegalArgumentException(
                    "Invalid size "
            );
        }
        return isExtraPortion() ? total.add(super.getPrice(size)): super.getPrice(size);
    }
    public String getDescription(){
        return getName() + " sandwich";
}
}

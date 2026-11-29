package com.pluralsight.toppings.extoppings;

import com.pluralsight.toppings.PremiumTopping;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    private String name;
    public Cheese(boolean extraPortion) {
        super(extraPortion);
        this.name = name;
    }
    @Override
    public BigDecimal getPrice (String size){
        return null;
    }

}

package com.pluralsight.toppings.extoppings;

import com.pluralsight.toppings.PremiumTopping;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    private  String name;

    public Meat(boolean extraPortion) {
        super(extraPortion);
        this.name = name;
    }
    @Override
    public BigDecimal getPrice(String size){
        return null;
    }
}

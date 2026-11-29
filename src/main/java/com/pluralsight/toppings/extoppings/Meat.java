package com.pluralsight.toppings.extoppings;

import com.pluralsight.toppings.PremiumTopping;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(boolean extraPortion,String name) {
        super(extraPortion, name);
    }
    @Override
    public BigDecimal getPrice(String size){
        return null;
    }
}

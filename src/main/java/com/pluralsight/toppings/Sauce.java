package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Sauce extends Topping {
    private String name;

    public Sauce(String name) {
        this.name = name;
    }
@Override
public BigDecimal getPrice(String size){
        return null;
}

}

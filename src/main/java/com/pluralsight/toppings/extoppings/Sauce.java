package com.pluralsight.toppings.extoppings;

import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;

public class Sauce extends Topping {

    public Sauce(String name) {
        super(name);

    }
@Override
public BigDecimal getPrice(String size){
        return BigDecimal.ZERO;
}

public String getDescription(){
        return getName();
}

}

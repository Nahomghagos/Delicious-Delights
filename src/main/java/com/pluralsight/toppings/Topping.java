package com.pluralsight.toppings;

import java.math.BigDecimal;

public abstract class Topping {
    public abstract BigDecimal getPrice(String size);
}

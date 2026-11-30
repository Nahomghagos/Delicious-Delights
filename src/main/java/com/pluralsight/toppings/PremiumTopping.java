package com.pluralsight.toppings;

import java.math.BigDecimal;

public class PremiumTopping extends Topping{
    private boolean extraPortion;

    public PremiumTopping(boolean extraPortion, String name) {
        super(name);
        this.extraPortion = extraPortion;
    }

    public boolean isExtraPortion() {
        return extraPortion;
    }

    public void setExtraPortion(boolean extraPortion) {
        this.extraPortion = extraPortion;
    }

    @Override
    public BigDecimal getPrice(String size) {
        return null;

    }
}

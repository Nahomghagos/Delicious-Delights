package com.pluralsight.order;

import java.math.BigDecimal;

public interface OrderItem {
    public BigDecimal getPrice();
    public String getDesctription();

}

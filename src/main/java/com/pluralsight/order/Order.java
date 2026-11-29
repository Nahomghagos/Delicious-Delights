package com.pluralsight.order;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Order {
    private List<OrderItem> items = new ArrayList<>();

    public Order(List<OrderItem> items) {
        this.items = items;
    }
    public void addItem(OrderItem item) {
        items.add(item);
    }
    public List<OrderItem> getitems(){
        return items;
    }
    public BigDecimal getTotal(List<OrderItem> items){
        BigDecimal total = new BigDecimal(0);

        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

}

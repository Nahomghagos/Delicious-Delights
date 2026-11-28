package com.pluralsight.order;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> items = new ArrayList<>();

    public Order(List<OrderItem> items) {
        this.items = items;
    }
    public void addItem(OrderItem item) {
        items.add(item);
    }
    public List<OrderItem> getTotal(){
        return items;
    }

}

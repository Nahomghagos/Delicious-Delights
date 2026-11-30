package com.pluralsight.order;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> items = new ArrayList<>();
    private boolean empty;
    public Order(List<OrderItem> items, boolean empty) {
        this.items = items;
        this.empty = empty;
    }
    public void addItem(OrderItem item) {
        items.add(item);
    }
    public boolean isEmpty() {
        return empty;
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
    public String getDescriptin(){
        return items + " " + (isEmpty() ? getRecietText() == null : getRecietText());
    }
    public String getRecietText() {
        String receipt = "";
        for (OrderItem item : items) {
            receipt = getDescriptin() + " -$" + getTotal(getitems());

            }
        return  receipt;
        }

    }



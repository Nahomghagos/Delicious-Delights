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
        empty = false;
    }
    public boolean isEmpty() {
        return empty;
    }
    public List<OrderItem> getItems(){
        return items;
    }
    public BigDecimal getTotal(){
        BigDecimal total = new BigDecimal(0);

        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }
    public String getReceiptText() {
        String receipt = "";
        if (isEmpty()) {
            return "your order is empty ";
        }
        for (OrderItem item : items) {
            receipt += item.getDescription() + " -$" + item.getPrice() + "\n";

            }
        return  receipt += "total" + " -$" + getTotal();
        }

    }



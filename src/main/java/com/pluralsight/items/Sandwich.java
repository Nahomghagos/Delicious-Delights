package com.pluralsight.items;

import com.pluralsight.order.OrderItem;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich implements OrderItem {
    private String bread;
    private String size;
    private boolean toasted;
    private List<Topping> toppings = new ArrayList<>();

    public Sandwich(String bread, String size,boolean toasted) {
        this.bread = bread;
        this.size = size;
        this.toasted= toasted;
    }

   public void addTopping(Topping topping) {
        toppings.add(topping);
   }
   public boolean isToasted(){
        return toasted;
   }
    @Override
    public BigDecimal getPrice() {
        return null;
    }

    @Override
    public String getDescription() {
        return "";
    }
}

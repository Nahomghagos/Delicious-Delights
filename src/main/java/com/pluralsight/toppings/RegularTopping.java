package com.pluralsight.toppings;

import java.math.BigDecimal;

public class RegularTopping extends Topping {
 private String name;

 public RegularTopping(String name) {
               super(name);
 }
 @Override
 public BigDecimal getPrice(String size){
  return new BigDecimal(0);
 }
}

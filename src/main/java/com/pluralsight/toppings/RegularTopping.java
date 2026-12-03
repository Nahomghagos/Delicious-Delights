package com.pluralsight.toppings;

import java.math.BigDecimal;
import java.util.Map;

public class RegularTopping extends Topping {
 private String name;


 public RegularTopping(String name) {
  super(name);
 }

 @Override
 public BigDecimal getPrice(String size) {
  return BigDecimal.ZERO;
 }

 @Override
 public String getDescription() {
  return getName();
 }
}

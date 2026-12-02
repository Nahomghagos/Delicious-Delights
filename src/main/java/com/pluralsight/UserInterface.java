package com.pluralsight;

import com.pluralsight.items.Chips;
import com.pluralsight.items.Drink;
import com.pluralsight.items.Sandwich;
import com.pluralsight.order.Order;
import com.pluralsight.order.OrderItem;
import com.pluralsight.toppings.Topping;
import com.pluralsight.toppings.extoppings.Meat;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class UserInterface {

    public static void main(String[] args) {


        List<String> sandwichSize = new ArrayList<>();
        List<String> meatChoice = new ArrayList<>();
        List<String> cheeseChoice = new ArrayList<>();
        List<String> toppingChoice = new ArrayList<>();
        List<String> sauceChoice = new ArrayList<>();
        List<String> drinkChoice = new ArrayList<>();
        List<String> drinkSize = new ArrayList<>();
        List<String> chipChoice = new ArrayList<>();

    }

    private static boolean ordering = true;
    private static Scanner myScanner = new Scanner(System.in);

    private static void menu() {
        while (ordering) {

            System.out.println(" D&D \n Delicious Delights");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            String menu = myScanner.nextLine();

            switch (menu) {
                case "1" -> Order();
                case "0" -> ordering = false;
            }


        }
    }

    private static void Order() {
        Order order = new Order(new ArrayList<>(), true);
        boolean ordering = true;

        while (ordering) {
            System.out.println("Order Menu");
            System.out.println("1) Add Sandwich ");
            System.out.println("2) Add Drink ");
            System.out.println("3) Add Chips ");
            System.out.println("4) Checkout ");
            System.out.println("0) Cancel Order ");

            Scanner myScanner = new Scanner(System.in);
            String choice = myScanner.nextLine();

            switch (choice) {
                case "1" -> addSandwich(order);
                case "2" -> addDrink();
                case "3" -> addChips();
                case "4" -> checkout();
                case "0" -> ordering = false;
                default -> menu();

            }

        }

    }
    private static void addSandwich(Order order) {
        System.out.println("Choose bread ");
        System.out.println("1) White");
        System.out.println("2) Wheat");
        System.out.println("3) Rye");
        System.out.println("4) Wrap");

        String breadChoice = myScanner.nextLine();
        String bread;

        switch (breadChoice) {
            case "1" -> bread = "white";
            case "2" -> bread = "wheat";
            case "3" -> bread = "rye";
            case "4" -> bread = "wrap";
            default -> {
                System.out.println("please try again ");
                return;
            }
        }

        System.out.println("sandwich size ");
        System.out.println("1) 4");
        System.out.println("2) 8");
        System.out.println("3) 12");

        String sizeChoice = myScanner.nextLine();
        String size;

        switch (sizeChoice) {
            case "1" -> size = "4";
            case "2" -> size = "8";
            case "3" -> size = "12";
            default -> {
                System.out.println("please try again ");
                return;
            }
        }

        System.out.println("would you like it toasted? ");
        System.out.println("1) Yes");
        System.out.println("2) No");

        String toastedChoice = myScanner.nextLine();
        boolean toasted;

        if (toastedChoice.equals("1")) {
            toasted = true;
        } else if (toastedChoice.equals("2")) {
            toasted = false;
        } else {
            System.out.println("please try again ");
            return;
        }

        Sandwich sandwich = new Sandwich(bread, size, toasted);
        order.addItem(sandwich);
    }
}



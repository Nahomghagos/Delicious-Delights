package com.pluralsight;

import com.pluralsight.items.Chips;
import com.pluralsight.items.Drink;
import com.pluralsight.items.Sandwich;
import com.pluralsight.order.Order;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.extoppings.Cheese;
import com.pluralsight.toppings.extoppings.Meat;
import com.pluralsight.toppings.extoppings.Sauce;
import java.util.ArrayList;
import java.util.Scanner;



public class UserInterface {

    public static void main(String[] args) {
        menu();
    }


    private static final Scanner myScanner = new Scanner(System.in);

    private static void menu() {
         boolean ordering = true;

        while (ordering) {

            System.out.println("D&D \n Delicious Delights");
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
            System.out.println("5) BLT");
            System.out.println("6) PhillyCheeseSteak");
            System.out.println("0) Cancel Order ");

            String choice = myScanner.nextLine();

            switch (choice) {
                case "1" -> addSandwich(order);
                case "2" -> addDrink(order);
                case "3" -> addChips(order);
                case "4" -> checkout(order);
                case "5" -> addBLT(order);
                case "6" -> addPhillyCheeseSteak(order);
                case "0" -> ordering = false;
            }

        }

    }
    private static void addSandwich(Order order) {



        System.out.println("Choose bread:");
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
                System.out.println("Please try again.");
                return;
            }
        }

        System.out.println("sandwich size:");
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
                System.out.println("Please try again.");
                return;
            }
        }

        System.out.println("would you like it toasted?");
        System.out.println("1) Yes");
        System.out.println("2) No");

        String toastedChoice = myScanner.nextLine();
        boolean toasted;

        if (toastedChoice.equals("1")) {
            toasted = true;
        } else if (toastedChoice.equals("2")) {
            toasted = false;
        } else {
            System.out.println("Please try again.");
            return;
        }


        Sandwich sandwich = new Sandwich(bread, size, toasted);
        addMeat(sandwich);
        addCheese(sandwich);
        addRegularTopping(sandwich);
        addSauce(sandwich);
        order.addItem(sandwich);

        System.out.println(sandwich.getDescription() + " -$" + sandwich.getPrice());
    }
    private static void addDrink(Order order) {
        System.out.println("Choose drink size:");
        System.out.println("1) Small");
        System.out.println("2) Medium");
        System.out.println("3) Large");

        String sizeChoice = myScanner.nextLine();
        String size;

        switch (sizeChoice) {
            case "1" -> size = "Small";
            case "2" -> size = "Medium";
            case "3" -> size = "Large";
            default -> {
                System.out.println("Please try again.");
                return;
            }
        }
        System.out.println("Choose drink flavor:");
        System.out.println("1) Cola");
        System.out.println("2) Lemonade");
        System.out.println("3) Iced Tea");
        System.out.println("4) Water");

        String flavorChoice = myScanner.nextLine();
        String flavor;

        switch (flavorChoice) {
            case "1" -> flavor = "cola";
            case "2" -> flavor = "lemonade";
            case "3" -> flavor = "iced tea";
            case "4" -> flavor = "water";
            default -> {
                System.out.println("Please try again.");
                return;
            }
        }

        Drink drink = new Drink(size, flavor);
        order.addItem(drink);
        System.out.println(drink.getDescription() +  " -$" + drink.getPrice());
    }
    private static void addChips(Order order) {
        System.out.println("Choose chips ");
        System.out.println("1) Classic");
        System.out.println("2) BBQ");
        System.out.println("3) Sour Cream");
        System.out.println("4) Salt and Vinegar");

        String chipChoice = myScanner.nextLine();
        String chipType;

        switch (chipChoice) {
            case "1" -> chipType = "classic";
            case "2" -> chipType = "bbq";
            case "3" -> chipType = "sour cream";
            case "4" -> chipType = "salt and vinegar";
            default -> {
                System.out.println("Please try again.");
                return;
            }
        }

        Chips chips = new Chips(chipType);
        order.addItem(chips);
        System.out.println(chips.getDescription() + " -$" + chips.getPrice());
    }
    private static void addMeat(Sandwich sandwich) {
        boolean addingMeat = true;


        while (addingMeat) {
            System.out.println("Choose meat:");
            System.out.println("1) Steak");
            System.out.println("2) Ham");
            System.out.println("3) Salami");

            String meatChoice = myScanner.nextLine();

            String meatName;

            switch (meatChoice) {
                case "1" -> meatName = "Steak";
                case "2" -> meatName = "Ham";
                case "3" -> meatName = "Salami";
                default ->{
                    System.out.println("Please try again.");
                    return;
                }

            }

            System.out.println("Extra?");
            System.out.println("1) Yes");
            System.out.println("2) No");

            String extraChoice = myScanner.nextLine();
            boolean extraPortion;

            if (extraChoice.equals("1")) {
                extraPortion = true;
            } else if (extraChoice.equals("2")) {
                extraPortion = false;
            } else {
                System.out.println("Please try again.");
                return;
            }

            Meat meat = new Meat(extraPortion, meatName);
            sandwich.addTopping(meat);

            addingMeat = false;
        }

    }
    private static void addCheese(Sandwich sandwich) {
        boolean addingCheese = true;

        while (addingCheese) {
            System.out.println("Choose cheese:");
            System.out.println("1) American");
            System.out.println("2) Provolone");
            System.out.println("3) Cheddar");
            System.out.println("4) Swiss");

            String cheeseChoice = myScanner.nextLine();

            String cheeseName;

            switch (cheeseChoice) {
                case "1" -> cheeseName = "American";
                case "2" -> cheeseName = "Provolone";
                case "3" -> cheeseName = "Cheddar";
                case "4" -> cheeseName = "Swiss";
                default -> {
                    System.out.println("Please try again.");
                    return;
                }
            }

            System.out.println("Extra?");
            System.out.println("1) Yes");
            System.out.println("2) No");

            String extraChoice = myScanner.nextLine();
            boolean extraPortion;

            if (extraChoice.equals("1")) {
                extraPortion = true;
            } else if (extraChoice.equals("2")) {
                extraPortion = false;
            } else {
                System.out.println("Please try again.");
                return;
            }

            Cheese cheese = new Cheese(extraPortion, cheeseName);
            sandwich.addTopping(cheese);

            addingCheese = false;
        }
    }
    private static void checkout(Order order) {
        if (order.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }

        ReceiptWriter receiptWriter = new ReceiptWriter();
        receiptWriter.printAndSaveReceipt(order);
    }
    private static void addSauce(Sandwich sandwich) {
        System.out.println("Choose a sauce:");
        System.out.println("1) Mayo");
        System.out.println("2) Mustard");
        System.out.println("3) Ketchup");
        System.out.println("4) Ranch");
        System.out.println("5) Thousand Islands");
        System.out.println("6) Vinaigrette");

        String sauceChoice = myScanner.nextLine();

        String sauceName;

        switch (sauceChoice) {
            case "1" -> sauceName = "Mayo";
            case "2" -> sauceName = "Mustard";
            case "3" -> sauceName = "Ketchup";
            case "4" -> sauceName = "Ranch";
            case "5" -> sauceName = "Thousand Islands";
            case "6" -> sauceName = "Vinaigrette";
            default -> {
                System.out.println("Please try again.");
                return;
            }
        }
        Sauce sauce = new Sauce(sauceName);
        sandwich.addTopping(sauce);

    }
    private static void addRegularTopping(Sandwich sandwich) {
        System.out.println("Choose a regular topping:");
        System.out.println("1) Lettuce");
        System.out.println("2) Peppers");
        System.out.println("3) Onions");
        System.out.println("4) Tomatoes");
        System.out.println("5) Jalapeños");
        System.out.println("6) Cucumbers");
        System.out.println("7) Pickles");
        System.out.println("8) Guacamole");
        System.out.println("9) Mushrooms");

        String toppingChoice = myScanner.nextLine();

        String toppingName;

        switch (toppingChoice) {
            case "1" -> toppingName = "Lettuce";
            case "2" -> toppingName = "Peppers";
            case "3" -> toppingName = "Onions";
            case "4" -> toppingName = "Tomatoes";
            case "5" -> toppingName = "Jalapeños";
            case "6" -> toppingName = "Cucumbers";
            case "7" -> toppingName = "Pickles";
            case "8" -> toppingName = "Guacamole";
            case "9" -> toppingName = "Mushrooms";
            default -> {
                System.out.println("Please try again.");
                return;
            }
        }

        RegularTopping topping = new RegularTopping(toppingName);
        sandwich.addTopping(topping);
    }
    private static void addBLT (Order order){
        Sandwich sandwich = new Sandwich("White","8",true);

        sandwich.addTopping(new Meat(false,"Bacon"));
        sandwich.addTopping(new Cheese(false,"Cheddar"));
        sandwich.addTopping(new RegularTopping("Lettuce"));
        sandwich.addTopping(new RegularTopping("Tomatoes"));
        sandwich.addTopping(new Sauce("Ranch"));

        order.addItem(sandwich);
        System.out.println(order.getReceiptText());
    }
    private static void addPhillyCheeseSteak (Order order){
        Sandwich sandwich = new Sandwich("White","8",true);

        sandwich.addTopping(new Meat(false,"Steak"));
        sandwich.addTopping(new Cheese(false,"American Cheese"));
        sandwich.addTopping(new RegularTopping("peppers"));
        sandwich.addTopping(new RegularTopping("Mayo"));
        sandwich.addTopping(new Sauce("Toasted"));

        order.addItem(sandwich);
        System.out.println(order.getReceiptText());
    }
}



package supermarket;

import supermarket.products.*;
import java.util.ArrayList;


public class Store {

    private ArrayList<GroceryProduct> inventory;

    //Constructor - creates a new store and initializes inventory

    public Store() {
        inventory = new ArrayList<>();
        initializeInventory();
    }


    private void initializeInventory() {
        // Add basic grocery products
        inventory.add(new GroceryProduct("White Bread", 2.5, 10));
        inventory.add(new GroceryProduct("Whole Wheat Bread", 3.0, 5));
        inventory.add(new GroceryProduct("Pasta", 1.8, 15));
        inventory.add(new GroceryProduct("Rice", 2.2, 0));
        inventory.add(new GroceryProduct("Cereal", 4.5, 20));


        inventory.add(new Beverage("Coca-Cola", 1.5, 0, SugarLevel.HIGH));
        inventory.add(new Beverage("Diet Coke", 1.5, 10, SugarLevel.ZERO));
        inventory.add(new Beverage("Orange Juice", 2.0, 5, SugarLevel.MEDIUM));
        inventory.add(new Beverage("Water", 0.5, 0, SugarLevel.ZERO));
        inventory.add(new Beverage("Lemonade", 1.8, 15, SugarLevel.HIGH));

        inventory.add(new DairyProduct("Whole Milk", 1.2, 0, Fat.FULL_FAT, SugarLevel.LOW));
        inventory.add(new DairyProduct("Skim Milk", 1.0, 5, Fat.ZERO, SugarLevel.LOW));
        inventory.add(new DairyProduct("Low-fat Yogurt", 0.9, 10, Fat.LIGHT, SugarLevel.MEDIUM));
        inventory.add(new DairyProduct("Greek Yogurt", 1.5, 0, Fat.FULL_FAT, SugarLevel.LOW));
        inventory.add(new DairyProduct("Cheddar Cheese", 3.5, 0, Fat.FULL_FAT, SugarLevel.ZERO));
        inventory.add(new DairyProduct("Light Cream Cheese", 2.0, 15, Fat.LIGHT, SugarLevel.LOW));
    }


    public void displayInventory() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║       SUPERMARKET INVENTORY            ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        for (int i = 0; i < inventory.size(); i++) {
            GroceryProduct product = inventory.get(i);
            System.out.println("[" + (i + 1) + "] " + product.display());
            System.out.println("    → Actual Price: $" + String.format("%.2f", product.getActualPrice()));
            System.out.println("─────────────────────────────────────────");
        }

        System.out.println("\nTotal products in stock: " + inventory.size());
    }

    public ArrayList<GroceryProduct> getInventory() {
        return inventory;
    }

    public GroceryProduct getProduct(int index) {
        if (index >= 0 && index < inventory.size()) {
            return inventory.get(index);
        }
        return null;
    }


    public int getProductCount() {
        return inventory.size();
    }
}

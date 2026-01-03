import supermarket.Store;
import supermarket.products.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Welcome message
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   WELCOME TO OUR SUPERMARKET!          ║");
        System.out.println("╚════════════════════════════════════════╝\n");


        Store myStore = new Store();


        myStore.displayInventory();

        // Example: Create a shopping cart
        System.out.println("\n\n╔════════════════════════════════════════╗");
        System.out.println("║         SHOPPING CART DEMO             ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        ArrayList<GroceryProduct> cart = new ArrayList<>();


        cart.add(myStore.getProduct(0));  // White Bread
        cart.add(myStore.getProduct(5));  // Coca-Cola
        cart.add(myStore.getProduct(10)); // Whole Milk
        cart.add(myStore.getProduct(12)); // Low-fat Yogurt


        System.out.println("Items in your cart:\n");
        double total = 0;

        for (int i = 0; i < cart.size(); i++) {
            GroceryProduct item = cart.get(i);
            System.out.println("[" + (i + 1) + "] " + item.display());
            double itemPrice = item.getActualPrice();
            System.out.println("    → Price: $" + String.format("%.2f", itemPrice));
            System.out.println("─────────────────────────────────────────");
            total += itemPrice;
        }


        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  TOTAL: $" + String.format("%-29.2f", total) + "║");
        System.out.println("╚════════════════════════════════════════╝");

        System.out.println("\nThank you for shopping with us!\n");
    }
}

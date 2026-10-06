import com.inventory.model.Product;
import com.inventory.service.Inventory;

public class App {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        boolean running = true;

        while(running) {

            IO.println("\n=== INVENTORY SYSTEM ===");
            IO.println("1. Add product");
            IO.println("2. Add stock");
            IO.println("3. Remove stock");
            IO.println("4. Remove product");
            IO.println("5. Search product");
            IO.println("6. Show inventory");
            IO.println("7. Show low stock");
            IO.println("8. Exit");

            String option = IO.readln("Choose an option: ");

            switch(option) {

                case "1":
                    addProduct(inventory);
                    break;

                case "2":
                    addStock(inventory);
                    break;

                case "3":
                    removeStock(inventory);
                    break;

                case "4":
                    removeProduct(inventory);
                    break;

                case "5":
                    searchProduct(inventory);
                    break;

                case "6":
                    showInventory(inventory);
                    break;

                case "7":
                    showLowStock(inventory);
                    break;

                case "8":
                    running = false;
                    IO.println("Closing inventory system...");
                    break;

                default:
                    IO.println("Invalid option");
            }
        }
    }

    public static void addProduct(Inventory inventory) {

        int id = Integer.parseInt(
            IO.readln("Product ID: ")
        );

        String name = IO.readln("Product name: ");

        double price = Double.parseDouble(
            IO.readln("Product price: ")
        );

        int quantity = Integer.parseInt(
            IO.readln("Initial quantity: ")
        );

        Product product = new Product(
            id,
            name,
            price
        );

        inventory.addProduct(product, quantity);
    }

    public static void addStock(Inventory inventory) {

        int id = Integer.parseInt(
            IO.readln("Product ID: ")
        );

        int quantity = Integer.parseInt(
            IO.readln("Quantity to add: ")
        );

        inventory.addStock(id, quantity);
    }

    public static void removeStock(Inventory inventory) {

        int id = Integer.parseInt(
            IO.readln("Product ID: ")
        );

        int quantity = Integer.parseInt(
            IO.readln("Quantity to remove: ")
        );

        inventory.removeStock(id, quantity);
    }

    public static void removeProduct(Inventory inventory) {

        int id = Integer.parseInt(
            IO.readln("Product ID: ")
        );

        inventory.removeProduct(id);
    }

    public static void searchProduct(Inventory inventory) {

        int id = Integer.parseInt(
            IO.readln("Product ID: ")
        );

        Product product = inventory.searchProduct(id);

        if(product == null) {
            IO.println("Product not found");
            return;
        }

        IO.println("Product found:");
        IO.println(product);
    }

    public static void showInventory(Inventory inventory) {

        IO.println("\n=== INVENTORY ===");

        inventory.showInventory();
    }

    public static void showLowStock(Inventory inventory) {

        int limit = Integer.parseInt(
            IO.readln("Low stock limit: ")
        );

        IO.println("\n=== LOW STOCK PRODUCTS ===");

        inventory.showLowStock(limit);
    }
}
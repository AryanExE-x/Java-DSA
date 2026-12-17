package LAB_ASSIGNMENTS.LabAssignment7;

import java.util.ArrayList;
import java.util.Scanner;

// Custom Checked Exception
class ProductNotFoundException extends Exception {

    ProductNotFoundException(String message) {
        super(message);
    }
}

// Product Class
class Product {

    private int productId;
    private String productName;
    private double price;
    private int quantity;

    Product(int productId, String productName, double price, int quantity) {

        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive.");
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        this.quantity = quantity;
    }

    void display() {

        System.out.println("Product ID   : " + productId);
        System.out.println("Product Name : " + productName);
        System.out.printf("Price        : %.2f%n", price);
        System.out.println("Quantity     : " + quantity);
        System.out.println("----------------------------");
    }
}

// Inventory Management Class
class Inventory {

    ArrayList<Product> products = new ArrayList<>();

    // 1. Add Product
    void addProduct(Product p) {
        products.add(p);
        System.out.println("Product added successfully!");
    }

    // 2. Search Product by ID
    Product searchProduct(int id) throws ProductNotFoundException {

        for (Product p : products) {

            if (p.getProductId() == id) {
                return p;
            }
        }

        throw new ProductNotFoundException("Product ID not found.");
    }

    // 3. Update Stock
    void updateStock(int id, int quantity) throws ProductNotFoundException {

        Product p = searchProduct(id);

        p.setQuantity(quantity);

        System.out.println("Stock updated successfully!");
    }

    // 4. Display all products
    void displayAll() {

        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        for (Product p : products) {
            p.display();
        }
    }

    // 5. Display product using separate array of references
    void displayByIndex(int index) {

        Product[] productArray = products.toArray(new Product[0]);

        try {

            if (index < 0 || index >= productArray.length) {
                throw new ArrayIndexOutOfBoundsException(
                    "Invalid product array index."
                );
            }

            productArray[index].display();

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}

// Main Class
public class Program5_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();

        while (true) {

            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product by ID");
            System.out.println("3. Update Stock");
            System.out.println("4. Display All Products");
            System.out.println("5. Display Product by Array Index");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                // ADD PRODUCT
                case 1:

                    try {

                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        Product p = new Product(id, name, price, quantity);

                        inventory.addProduct(p);

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                // SEARCH PRODUCT
                case 2:

                    try {

                        System.out.print("Enter Product ID to search: ");
                        int id = sc.nextInt();

                        Product p = inventory.searchProduct(id);

                        System.out.println("\nProduct Found:");
                        p.display();

                    } catch (ProductNotFoundException e) {

                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                // UPDATE STOCK
                case 3:

                    try {

                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter new quantity: ");
                        int quantity = sc.nextInt();

                        inventory.updateStock(id, quantity);

                    } catch (ProductNotFoundException e) {

                        System.out.println("Error: " + e.getMessage());

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());

                    } finally {

                        System.out.println("Stock update attempt completed.");
                    }

                    break;

                // DISPLAY ALL PRODUCTS
                case 4:

                    inventory.displayAll();
                    break;

                // DISPLAY PRODUCT BY ARRAY INDEX
                case 5:

                    System.out.print("Enter array index (0 onwards): ");
                    int index = sc.nextInt();

                    inventory.displayByIndex(index);

                    break;

                // EXIT
                case 6:

                    System.out.println("Exiting Inventory System.");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid menu choice!");
            }
        }
    }
}

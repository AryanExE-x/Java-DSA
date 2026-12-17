package LAB_ASSIGNMENTS.LabAssignment7;


import java.util.ArrayList;
import java.util.Scanner;

// Custom checked exception
class ProductNotFoundException extends Exception {
    ProductNotFoundException(){
        super();
    }
    ProductNotFoundException(String msg) {
        super(msg);
    }
}

// Product class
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

    public int getQuantity() {
        return quantity;
    }

    public void updateStock(int quantity) throws ProductNotFoundException {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        this.quantity = quantity;
    }

    public void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: Rs. " + price);
        System.out.println("Quantity: " + quantity);
    }
}

// Inventory management class
class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
        System.out.println("Product added successfully.");
    }

    public Product searchById(int id) throws ProductNotFoundException {
        
            for (Product p : products) {
                if (p.getProductId() == id) {
                    return p;
                }
            }
            throw new ProductNotFoundException("Product with id " + id + " not found");
    
    }

    public void updateStock(int id, int quantity) {
        try {
            Product p = searchById(id);
            p.updateStock(quantity);
            System.out.println("Stock updated successfully.");
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Stock update attempt completed.");
        }
    }

    public Product[] getProductArray() {
        return products.toArray(new Product[0]);
    }
}

public class Program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        try {
            System.out.print("Enter product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter product name: ");
            String name = sc.nextLine();

            System.out.print("Enter price: ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            Product p = new Product(id, name, price, quantity);
            inventory.addProduct(p);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Add another product
        try {
            Product p2 = new Product(102, "Keyboard", 1500, 10);
            inventory.addProduct(p2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Search product
        try {
            System.out.print("Enter product ID to search: ");
            int searchId = sc.nextInt();

            Product p = inventory.searchById(searchId);
            p.display();

        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Update stock
        System.out.print("Enter product ID to update stock: ");
        int updateId = sc.nextInt();

        System.out.print("Enter new quantity: ");
        int newQuantity = sc.nextInt();

        inventory.updateStock(updateId, newQuantity);

        // Display a product using an array of references
        Product[] productArray = inventory.getProductArray();

        try {
            System.out.print("Enter array index to display product: ");
            int index = sc.nextInt();

            productArray[index].display();

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid product array index.");
        }

        sc.close();
    }
}

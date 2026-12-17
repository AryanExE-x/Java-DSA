package LAB_ASSIGNMENTS.LabAssignment8;
import java.util.*;

interface Discountable{
    double getFinalPrice();
}

abstract class Product{
    private int productId;
    private String name;
    private double price;

    Product(int productId,String name,double price){
        if(price<0||!Double.isFinite(price)){
            throw new IllegalArgumentException("Price cannot be negative or invalid!");
        }

        if(name==null||name.trim().isEmpty()){
            throw new IllegalArgumentException("Product name cannot be empty!");
        }

        this.productId=productId;
        this.name=name;
        this.price=price;
    }

    public int getProductId(){
        return productId;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    abstract double calculateDiscount();

    public void displayProduct(){
        System.out.println("Product ID: "+productId);
        System.out.println("Product Name: "+name);
        System.out.println("Original Price: Rs. "+price);
        System.out.println("Discount: Rs. "+calculateDiscount());
    }
}

class Electronics extends Product implements Discountable{
    private final double discountPercentage=10;

    Electronics(int id,String name,double price){
        super(id,name,price);

        if(discountPercentage<0||discountPercentage>100){
            throw new IllegalArgumentException("Invalid discount percentage!");
        }
    }

    @Override
    double calculateDiscount(){
        return getPrice()*discountPercentage/100;
    }

    @Override
    public double getFinalPrice(){
        return getPrice()-calculateDiscount();
    }
}

class Clothing extends Product implements Discountable{
    private final double discountPercentage=20;

    Clothing(int id,String name,double price){
        super(id,name,price);

        if(discountPercentage<0||discountPercentage>100){
            throw new IllegalArgumentException("Invalid discount percentage!");
        }
    }

    @Override
    double calculateDiscount(){
        return getPrice()*discountPercentage/100;
    }

    @Override
    public double getFinalPrice(){
        return getPrice()-calculateDiscount();
    }
}

public class Program5{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Product> products=new ArrayList<>();

        System.out.print("Enter number of products: ");
        int n=sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n;i++){
            System.out.println("\n===== Product "+(i+1)+" =====");
            System.out.println("1. Electronics");
            System.out.println("2. Clothing");
            System.out.print("Choose product category: ");
            int choice=sc.nextInt();
            sc.nextLine();

            try{
                System.out.print("Enter Product ID: ");
                int id=sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Product Name: ");
                String name=sc.nextLine();

                System.out.print("Enter Product Price: ");
                double price=sc.nextDouble();

                Product p;

                if(choice==1){
                    p=new Electronics(id,name,price);
                }
                else if(choice==2){
                    p=new Clothing(id,name,price);
                }
                else{
                    System.out.println("Invalid product category!");
                    continue;
                }

                products.add(p);
                System.out.println("Product added successfully!");
            }
            catch(IllegalArgumentException e){
                System.out.println("Error: "+e.getMessage());
            }
        }

        double totalValue=0;

        System.out.println("\n===== ONLINE SHOPPING SYSTEM =====");

        if(products.isEmpty()){
            System.out.println("No products available.");
        }

        for(Product p:products){
            System.out.println("\n-----------------------------");

            p.displayProduct();

            Discountable d=(Discountable)p;

            System.out.printf("Final Price: Rs. %.2f%n",d.getFinalPrice());

            totalValue+=d.getFinalPrice();
        }

        System.out.println("\n=============================");
        System.out.printf("Total Value After Discounts: Rs. %.2f%n",totalValue);

        sc.close();
    }
}
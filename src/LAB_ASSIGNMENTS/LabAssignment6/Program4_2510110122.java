package LAB_ASSIGNMENTS.LabAssignment6;
class Product{
    int productId;
    String name;
    double price;

    Product(int productId,String name,double price){
        this.productId=productId;
        this.name=name;
        this.price=price;
    }

    double calculateDiscount(){
        return price*0.05;
    }

    double calculateFinalPrice(){
        return price-calculateDiscount();
    }

    void displayDetails(){
        System.out.println("Product ID: "+productId);
        System.out.println("Name: "+name);
        System.out.println("Price: "+price);
        System.out.println("Discount: "+calculateDiscount());
        System.out.println("Final Price: "+calculateFinalPrice());
    }
}

class ElectronicProduct extends Product{
    String brand;
    int warrantyYears;

    ElectronicProduct(int productId,String name,double price,String brand,int warrantyYears){
        super(productId,name,price);
        this.brand=brand;
        this.warrantyYears=warrantyYears;
    }

    @Override
    double calculateDiscount(){
        return super.calculateDiscount();
    }

    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Brand: "+brand);
        System.out.println("Warranty: "+warrantyYears+" years");
    }
}

class Laptop extends ElectronicProduct{
    int ram;
    String processor;

    Laptop(int productId,String name,double price,String brand,int warrantyYears,int ram,String processor){
        super(productId,name,price,brand,warrantyYears);
        this.ram=ram;
        this.processor=processor;
    }

    @Override
    double calculateDiscount(){
        return super.calculateDiscount();
    }

    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("RAM: "+ram+" GB");
        System.out.println("Processor: "+processor);
    }
}

public class Program4_2510110122 {
    public static void main(String[] args){
        Product[] products={
            new Product(101,"Chair",5000),
            new ElectronicProduct(102,"Television",40000,"Samsung",2),
            new Laptop(103,"Laptop A",80000,"Dell",3,16,"Intel i7"),
            new Laptop(104,"Laptop B",100000,"HP",2,32,"Intel i9")
        };

        for(Product product:products){ //for each loop
            product.displayDetails();
            // System.out.println("Final Price: "+product.calculateFinalPrice());
            System.out.println();
        }
    }
}

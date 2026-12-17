package LAB_ASSIGNMENTS.LabAssignment6;
class Vehicle{
    String vehicleNumber;
    String brand;
    double rentPerDay;

    Vehicle(String vehicleNumber,String brand,double rentPerDay){
        this.vehicleNumber=vehicleNumber;
        this.brand=brand;
        this.rentPerDay=rentPerDay;
    }

    double calculateRent(int days){
        return rentPerDay*days;
    }

    void displayDetails(){
        System.out.println("Vehicle Number: "+vehicleNumber);
        System.out.println("Brand: "+brand);
        System.out.println("Rent Per Day: "+rentPerDay);
        System.out.println("Total Rent: "+calculateRent(7));
    }
}

class Car extends Vehicle{
    Car(String vehicleNumber,String brand,double rentPerDay){
        super(vehicleNumber,brand,rentPerDay);
    }

    @Override
    double calculateRent(int days){
        double rent=rentPerDay*days;
        if(days>5)
            rent=rent*0.90;
        return rent;
    }
}

class Bike extends Vehicle{
    Bike(String vehicleNumber,String brand,double rentPerDay){
        super(vehicleNumber,brand,rentPerDay);
    }

    @Override
    double calculateRent(int days){
        return rentPerDay*days+100;
    }
}

class Truck extends Vehicle{
    Truck(String vehicleNumber,String brand,double rentPerDay){
        super(vehicleNumber,brand,rentPerDay);
    }

    @Override
    double calculateRent(int days){
        return rentPerDay*days+500;
    }
}
public class Program2_2510110122 {
    public static void main(String[] args){
        Vehicle[] vehicles={
            new Car("C101","Toyota",2000),
            new Bike("B202","Honda",800),
            new Truck("T303","Tata",3000)
        };

        int days=6;
        for(int i=0;i<vehicles.length;i++){
            vehicles[i].displayDetails();
            System.out.println("Rent for "+days+" days: "+vehicles[i].calculateRent(days));
            System.out.println();
        }
    }
}

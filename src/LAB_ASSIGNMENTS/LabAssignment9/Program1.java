package LAB_ASSIGNMENTS.LabAssignment9;
import java.util.Scanner;

interface Switchable {
    void turnOn();
    void turnOff();
}

interface Monitorable {
    double getEnergyConsumption();
}

class SmartLight implements Switchable, Monitorable {
    @Override 
    public void turnOn() {
        System.out.println("Smart Light is ON");
    }
    @Override 
    public void turnOff() {
        System.out.println("Smart Light is OFF");
    }
    @Override 
    public double getEnergyConsumption() {
        return 10.5;
    }
}

class SmartFan implements Switchable, Monitorable {
    @Override 
    public void turnOn() {
        System.out.println("Smart Fan is ON");
    }
    @Override 
    public void turnOff() {
        System.out.println("Smart Fan is OFF");
    }
    @Override 
    public double getEnergyConsumption() {
        return 45.0;
    }
}

class SmartAC implements Switchable, Monitorable {
    @Override 
    public void turnOn() {
        System.out.println("Smart AC is ON");
    }
    @Override 
    public void turnOff() {
        System.out.println("Smart AC is OFF");
    }
    @Override 
    public double getEnergyConsumption() {
        return 1500.0;
    }
}

public class Program1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SmartLight light = new SmartLight();
        SmartFan fan = new SmartFan();
        SmartAC ac = new SmartAC();

        int choice;

        do {
            System.out.println("\n===== SMART HOME AUTOMATION =====");
            System.out.println("1. Smart Light");
            System.out.println("2. Smart Fan");
            System.out.println("3. Smart AC");
            System.out.println("4. Display All Energy Consumption");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 3) {

                System.out.println("1. Turn ON");
                System.out.println("2. Turn OFF");

                System.out.print("Enter operation: ");
                int operation = sc.nextInt();

                Switchable device=null;

                if (choice == 1) {
                    device = light;
                }
                else if (choice == 2) {
                    device = fan;
                }
                else if (choice == 3) {
                    device = ac;
                }

                if (operation == 1) {
                    device.turnOn();
                }
                else if (operation == 2) {
                    device.turnOff();
                }
                else {
                    System.out.println("Invalid operation!");
                }
            }

            else if (choice == 4) {

                System.out.println("\n===== ENERGY CONSUMPTION =====");

                System.out.println("Smart Light: " + light.getEnergyConsumption() + " Watts");

                System.out.println("Smart Fan: " + fan.getEnergyConsumption() + " Watts");

                System.out.println("Smart AC: " + ac.getEnergyConsumption() + " Watts");
            }

            else if (choice == 5) {
                System.out.println("Exiting Smart Home System...");
            }

            else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
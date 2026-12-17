package LAB_ASSIGNMENTS.LabAssignment7;


import java.util.Scanner;

// 1. Exception for age less than 21
class LegalAgeException extends Exception {
    LegalAgeException() {
        super();
    }

    LegalAgeException(String msg) {
        super(msg);
    }

    public String toString() {
        return "LegalAgeException: " + getMessage();
    }
}

// 2. Exception if a word is a number
class WordANumberException extends Exception {
    WordANumberException() {
        super();
    }

    WordANumberException(String msg) {
        super(msg);
    }

    public String toString() {
        return "WordANumberException: " + getMessage();
    }
}

// 3. Exception if two brand names are different
class BrandNotSameException extends Exception {
    BrandNotSameException() {
        super();
    }

    BrandNotSameException(String msg) {
        super(msg);
    }

    public String toString() {
        return "BrandNotSameException: " + getMessage();
    }
}

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. LegalAgeException
        try {
            System.out.print("Enter age: ");
            int age = sc.nextInt();

            if (age < 21) {
                throw new LegalAgeException("Age must be at least 21.");
            }

            System.out.println("Age is valid.");
        } catch (LegalAgeException e) {
            System.out.println(e.toString());
        }

        sc.nextLine(); // Consume newline

        // 2. WordANumberException
        try {
            System.out.print("Enter a word: ");
            String word = sc.nextLine();

            if (word.matches("[+-]?\\d+(\\.\\d+)?")) {
                throw new WordANumberException("The entered word is actually a number.");
            }

            System.out.println("The input is not a number.");
        } catch (WordANumberException e) {
            System.out.println(e.toString());
        }

        // 3. BrandNotSameException
        try {
            System.out.print("Enter first brand: ");
            String brand1 = sc.nextLine();

            System.out.print("Enter second brand: ");
            String brand2 = sc.nextLine();

            if (!brand1.equalsIgnoreCase(brand2)) {
                throw new BrandNotSameException("Both brand names must be the same.");
            }

            System.out.println("Both brands are the same.");
        } catch (BrandNotSameException e) {
            System.out.println(e.toString());
        }

        sc.close();
    }
}

package LAB_ASSIGNMENTS.LabAssignment4;

import java.util.Scanner;

public class guessNumberRandom {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int number = (int) (Math.random() * 101);
        System.out.println("Secret: " + number);
        System.out.println("You have to guess a number from 0 to 100");
        int guess;
        do{
            System.out.print("Whats your guess: ");
            guess=input.nextInt();
            if(guess<number) System.out.println("Guess a larger number");
            else if(guess>number) System.out.println("Guess a smaller number");
        }while(guess!=number);
        System.out.printf("Congrats you have guessed the number successfully which is %d",guess);
        input.close();
    }
}

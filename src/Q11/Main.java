package Q11;
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secret = new Random().nextInt(100) + 1;
        int guess;

        System.out.println("Guess a number between 1 and 100!");
        do {
            System.out.print("Your guess: ");
            guess = sc.nextInt();
            if (guess < secret) System.out.println("Too low!");
            else if (guess > secret) System.out.println("Too high!");
            else System.out.println("Correct! The number was " + secret);
        } while (guess != secret);
    }
}
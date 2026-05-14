package Q10;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word or phrase: ");
        String input = sc.nextLine().toLowerCase().replaceAll("[^a-z0-9]", "");
        String reversed = new StringBuilder(input).reverse().toString();

        if (input.equals(reversed)) System.out.println("It is a palindrome!");
        else System.out.println("It is NOT a palindrome.");
    }
}
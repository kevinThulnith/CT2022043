package Q7;
import java.util.Scanner;

public class Main {
    static int countDigits(int n) {
        if (n == 0) return 1;
        n = Math.abs(n);
        int count = 0;
        while (n > 0) { count++; n /= 10; }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input;
        do {
            System.out.print("Enter an integer (negative to stop): ");
            input = sc.nextInt();
            if (input >= 0)
                System.out.println("Number of digits: " + countDigits(input));
        } while (input >= 0);
    }
}
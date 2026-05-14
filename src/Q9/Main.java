package Q9;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int s = 0; s < rows - i; s++) System.out.print(" ");
            for (int s = 0; s < 2 * i - 1; s++) System.out.print("*");
            System.out.println();
        }
    }
}
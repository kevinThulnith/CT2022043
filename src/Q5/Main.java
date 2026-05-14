package Q5;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] entrees    = {"Tofu Burger", "Cajun Chicken", "Buffalo Wings", "Rainbow Fillet"};
        double[] ePrice     = {3.49, 4.59, 3.99, 2.99};
        String[] sides      = {"Rice Cracker", "No-Salt Fries", "Zucchini", "Brown Rice"};
        double[] sPrice     = {0.79, 0.69, 1.09, 0.59};
        String[] drinks     = {"Cafe Mocha", "Cafe Latte", "Espresso", "Oolong Tea"};
        double[] dPrice     = {1.99, 1.90, 2.49, 0.99};

        String[] orderNames = new String[50];
        double[] orderPrices = new double[50];
        int[] orderQtys = new int[50];
        int orderCount = 0;

        boolean ordering = true;

        while (ordering) {
            System.out.println("\n--- Categories ---");
            System.out.println("1. Entree\n2. Side Dish\n3. Drink\n0. Checkout");
            System.out.print("Select category: ");
            int cat = sc.nextInt();

            if (cat == 0) {
                ordering = false;
            } else {
                String[] items;
                double[] prices;

                if (cat == 1)      { items = entrees; prices = ePrice; }
                else if (cat == 2) { items = sides;   prices = sPrice; }
                else               { items = drinks;  prices = dPrice; }

                System.out.println("\n--- Items ---");
                for (int i = 0; i < items.length; i++)
                    System.out.printf("%d. %-20s $%.2f%n", i+1, items[i], prices[i]);

                System.out.print("Select item ID: ");
                int itemId = sc.nextInt() - 1;
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                orderNames[orderCount]  = items[itemId];
                orderPrices[orderCount] = prices[itemId];
                orderQtys[orderCount]   = qty;
                orderCount++;
            }
        }

        System.out.println("\n========== ORDER SUMMARY ==========");
        System.out.printf("%-20s %6s %4s %8s%n", "Item", "Price", "Qty", "Subtotal");
        System.out.println("------------------------------------");
        double total = 0;
        for (int i = 0; i < orderCount; i++) {
            double sub = orderPrices[i] * orderQtys[i];
            total += sub;
            System.out.printf("%-20s $%5.2f %4d $%7.2f%n",
                    orderNames[i], orderPrices[i], orderQtys[i], sub);
        }
        System.out.println("------------------------------------");
        System.out.printf("%-20s %16s$%6.2f%n", "TOTAL", "", total);
    }
}
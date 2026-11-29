import java.util.Scanner;

class Sales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] sales = new double[5];
        double total = 0, max = 0, min = Double.MAX_VALUE;
        int maxId = 0, minId = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter sales of salesperson " + (i + 1) + ": ");
            sales[i] = sc.nextDouble();

            total = total + sales[i];

            if (sales[i] > max) {
                max = sales[i];
                maxId = i + 1;
            }

            if (sales[i] < min) {
                min = sales[i];
                minId = i + 1;
            }
        }

        System.out.println("\nSales Details:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Salesperson " + (i + 1) + " : " + sales[i]);
        }

        double avg = total / 5;

        System.out.println("Total Sales = " + total);
        System.out.println("Average Sales = " + avg);
        System.out.println("Maximum Sale = Salesperson " + maxId + " : " + max);
        System.out.println("Minimum Sale = Salesperson " + minId + " : " + min);

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        System.out.println("Salespersons exceeding " + amount + ":");
        for (int i = 0; i < 5; i++) {
            if (sales[i] > amount) {
                System.out.println("Salesperson " + (i + 1) + " : " + sales[i]);
            }
        }

        sc.close();
    }
}
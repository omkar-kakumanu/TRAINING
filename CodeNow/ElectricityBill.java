import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of units consumed: ");
        int units = sc.nextInt();
        double bill = 0;

        if (units <= 100) {
            bill = units * 3.00;
        } else if (units <= 300) {
            bill = (100 * 3.00) + ((units - 100) * 5.00);
        } else if (units <= 500) {
            bill = (100 * 3.00) + (200 * 5.00) + ((units - 300) * 7.00);
        } else {
            bill = (100 * 3.00) + (200 * 5.00) + (200 * 7.00) + ((units - 500) * 10.00);
        }

        if (bill > 1000) {
            double surcharge = bill * 0.05;
            bill += surcharge;
        }

        System.out.println(bill);
        sc.close();
    }
}

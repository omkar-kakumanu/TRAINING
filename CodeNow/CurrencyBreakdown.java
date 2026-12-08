import java.util.Scanner;

public class CurrencyBreakdown {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the amount: ");
        int amount = scanner.nextInt();

        int n1000 = amount / 1000;
        amount %= 1000;

        int n500 = amount / 500;
        amount %= 500;

        int n200 = amount / 200;
        amount %= 200;

        int n100 = amount / 100;
        amount %= 100;

        int n50 = amount / 50;
        amount %= 50;

        int n20 = amount / 20;
        amount %= 20;

        int n10 = amount / 10;
        amount %= 10;

        int n5 = amount / 5;
        amount %= 5;

        int n2 = amount / 2;
        amount %= 2;

        int n1 = amount / 1;

        System.out.println("1000 -> " + n1000);
        System.out.println("500 -> " + n500);
        System.out.println("200 -> " + n200);
        System.out.println("100 -> " + n100);
        System.out.println("50 -> " + n50);
        System.out.println("20 -> " + n20);
        System.out.println("10 -> " + n10);
        System.out.println("5 -> " + n5);
        System.out.println("2 -> " + n2);
        System.out.println("1 -> " + n1);

        scanner.close();
    }
}

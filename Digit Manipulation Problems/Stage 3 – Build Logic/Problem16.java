// 16. Sum of Odd Digits
// Problem Statement
// Find the sum of all odd digits in N.
// Sample Input
// 58321
// Sample Output
// 9


import java.util.Scanner;

public class Problem16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int sum = 0;

        while (n != 0) {

            int digit = n % 10;

            // Add only odd digits
            if (digit % 2 != 0) {
                sum = sum + digit;
            }

            n = n / 10;
        }

        System.out.println("Sum of all odd digits: " + sum);

        sc.close();
    }
}

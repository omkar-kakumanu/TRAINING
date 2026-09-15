// 11. Reverse a Number
// Problem Statement
// Given an integer N, reverse its digits and print the result.
// Sample Input
// 12340
// Sample Output
// 4321


//package Stage 3 – Build Logic;

import java.util.Scanner;

public class Problem11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int reverse = 0;

        n = Math.abs(n);

        while (n != 0) {

            // Get the last digit
            int digit = n % 10;

            // Add the digit to the reversed number
            reverse = reverse * 10 + digit;

            // Remove the last digit
            n = n / 10;
        }

        // Restore negative sign if original number was negative
        if (original < 0) {
            reverse = -reverse;
        }

        System.out.println("Reversed number: " + reverse);

        sc.close();
    }
}

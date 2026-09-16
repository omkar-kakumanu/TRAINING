// 17. Product of Non-Zero Digits
// Problem Statement
// Find the product of all non-zero digits in N.
// Sample Input
// 10234
// Sample Output
// 24


//package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int product = 1;

        while (n != 0) {

            int digit = n % 10;

            // Multiply only non-zero digits
            if (digit != 0) {
                product = product * digit;
            }

            n = n / 10;
        }

        System.out.println("Product of all non-zero digits: " + product);

        sc.close();
    }
}
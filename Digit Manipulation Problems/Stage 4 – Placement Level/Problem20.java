// 20. Sum of Prime Digits
// Problem Statement
// Find the sum of prime digits 2, 3, 5 and 7 present in N.
// Sample Input
// 57234
// Sample Output
// 17


// package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem20 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int sum = 0;

        while (n != 0) {

            int digit = n % 10;

            // Prime digits are 2, 3, 5 and 7
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                sum = sum + digit;
            }

            n = n / 10;
        }

        System.out.println("Sum of prime digits: " + sum);

        sc.close();
    }
}
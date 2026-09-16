// 21. Check Armstrong Number
// Problem Statement
// Determine whether N is an Armstrong number.
// Sample Input
// 153
// Sample Output
// YES


// Armstrong sum = digit1^n + digit2^n + ... + digitN^n

// 153 = 1³ + 5³ + 3³
//     = 1 + 125 + 27
//     = 153


// package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem21 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Negative numbers are not Armstrong numbers.");
            sc.close();
            return;
        }

        int original = number;

        // Count the number of digits
        int digits = 0;
        int temp = number;

        if (temp == 0) {
            digits = 1;
        } else {
            while (temp != 0) {
                digits++;
                temp = temp / 10;
            }
        }

        // Calculate the Armstrong sum
        int sum = 0;
        temp = number;

        while (temp != 0) {

            int digit = temp % 10;

            // Calculate digit raised to the number of digits
            int power = 1;

            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }

            sum = sum + power;

            temp = temp / 10;
        }

        // Special case for 0
        if (number == 0) {
            sum = 0;
        }

        if (sum == original) {
            System.out.println("The number is an Armstrong number.");
        } else {
            System.out.println("The number is not an Armstrong number.");
        }

        sc.close();
    }
}

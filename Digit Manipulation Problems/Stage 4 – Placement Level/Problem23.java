// 23. Check Harshad Number
// Problem Statement
// Determine whether N is divisible by the sum of its digits.
// Sample Input
// 18
// Sample Output
// YES


// package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem23 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive number.");
            sc.close();
            return;
        }

        int original = number;
        int sum = 0;

        // Calculate the sum of digits
        while (number != 0) {

            int digit = number % 10;
            sum = sum + digit;

            number = number / 10;
        }

        // Check divisibility by digit sum
        if (original % sum == 0) {
            System.out.println("The number is a Harshad number.");
        } else {
            System.out.println("The number is not a Harshad number.");
        }

        sc.close();
    }
}

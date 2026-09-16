// 22. Check Strong Number
// Problem Statement
// Determine whether the sum of factorials of the digits equals N.
// Sample Input
// 145
// Sample Output
// YES


// 145 = 1! + 4! + 5!
//     = 1 + 24 + 120
//     = 145

// package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem22 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Negative numbers are not Strong numbers.");
            sc.close();
            return;
        }

        int original = number;
        int sum = 0;

        // Special case for 0
        if (number == 0) {
            sum = 1; // 0! = 1
        }

        while (number != 0) {

            int digit = number % 10;

            // Calculate factorial of the digit
            int factorial = 1;

            for (int i = 1; i <= digit; i++) {
                factorial = factorial * i;
            }

            sum = sum + factorial;

            number = number / 10;
        }

        // Compare factorial sum with original number
        if (sum == original) {
            System.out.println("The number is a Strong number.");
        } else {
            System.out.println("The number is not a Strong number.");
        }

        sc.close();
    }
}

// 24. Check Automorphic Number
// Problem Statement
// Determine whether N² ends with N.
// Sample Input
// 25
// Sample Output
// YES

// 25² = 625
// 625 ends with 25


// package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem24 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Negative numbers are not considered here.");
            sc.close();
            return;
        }

        int square = number * number;

        // Find 10^numberOfDigits
        int powerOfTen = 1;
        int temp = number;

        if (temp == 0) {
            powerOfTen = 10;
        } else {

            while (temp != 0) {
                powerOfTen = powerOfTen * 10;
                temp = temp / 10;
            }
        }

        // Extract the ending digits of the square
        int endingPart = square % powerOfTen;

        if (endingPart == number) {
            System.out.println("The number is an Automorphic number.");
        } else {
            System.out.println("The number is not an Automorphic number.");
        }

        sc.close();
    }
}

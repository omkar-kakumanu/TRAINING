// 5. Find the Largest Digit
// Problem Statement
// Given an integer N, find the largest digit present in the number.
// Sample Input
// 58321
// Sample Output
// 8

import java.util.Scanner;

public class Problem5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int largest = 0;

        while (n != 0) {

            int digit = n % 10;

            // Check whether the current digit is larger
            if (digit > largest) {
                largest = digit;
            }

            n = n / 10;
        }

        System.out.println("Largest digit in the number: " + largest);

        sc.close();
    }
}
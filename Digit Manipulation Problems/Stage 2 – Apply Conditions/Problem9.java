// 9. Count Zeros in a Number
// Problem Statement
// Given an integer N, count how many times digit 0 occurs in it.
// Sample Input
// 10203040
// Sample Output
// 4


//package Stage 2 – Apply Conditions;

import java.util.Scanner;

public class Problem9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int count = 0;

        // Extract every digit
        while (n != 0) {

            int digit = n % 10;

            // Check whether the digit is zero
            if (digit == 0) {
                count++;
            }

            n = n / 10;
        }

        System.out.println("Number of zeros: " + count);

        sc.close();
    }
}

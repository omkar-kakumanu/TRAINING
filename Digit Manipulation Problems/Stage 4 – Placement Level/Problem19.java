// 19. Count Digits Less Than 5
// Problem Statement
// Count digits less than 5 in N.
// Sample Input
// 58321
// Sample Output
// 3


// package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int count = 0;

        while (n != 0) {

            int digit = n % 10;

            // Count digits less than 5
            if (digit < 5) {
                count++;
            }

            n = n / 10;
        }

        System.out.println("Number of digits less than 5: " + count);

        sc.close();
    }
}

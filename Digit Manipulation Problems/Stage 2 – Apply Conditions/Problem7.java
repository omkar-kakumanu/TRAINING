// 7. Count Even Digits
// Problem Statement
// Given an integer N, count the number of even digits present in it.
// Sample Input
// 58321
// Sample Output
// 2


// Stage 2 – Apply Conditions

import java.util.Scanner;

public class Problem7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int count = 0;

        // Special case: 0 is an even digit
        if (n == 0) {
            count = 1;
        }

        while (n != 0) {

            int digit = n % 10;

            // A digit is even if it is divisible by 2
            if (digit % 2 == 0) {
                count++;
            }

            n = n / 10;
        }

        System.out.println("Number of even digits: " + count);

        sc.close();
    }
}

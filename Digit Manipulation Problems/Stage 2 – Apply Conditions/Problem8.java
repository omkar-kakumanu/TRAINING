// 8. Count Odd Digits
// Problem Statement
// Given an integer N, count the number of odd digits present in it.
// Sample Input
// 58321
// Sample Output
// 3


//package Stage 2 – Apply Conditions;

import java.util.Scanner;

public class Problem8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int count = 0;

        while (n != 0) {

            int digit = n % 10;

            // A digit is odd if it is not divisible by 2
            if (digit % 2 != 0) {
                count++;
            }

            n = n / 10;
        }

        System.out.println("Number of odd digits: " + count);

        sc.close();
    }
}

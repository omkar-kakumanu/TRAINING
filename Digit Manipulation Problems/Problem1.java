// 1. Count the Number of Digits
// Problem Statement
// Given an integer N, count the total number of digits in the number.
// Sample Input
// 58321
// Sample Output
// 5


import java.util.Scanner;

public class Problem1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read the number from the user
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int count = 0;

        if (n == 0) {
            count = 1;
        } else {

            // Convert negative number to positive
            n = Math.abs(n);

            while (n != 0) {
                n = n / 10;
                count++;
            }
        }

        System.out.println("Total number of digits: " + count);

        sc.close();
    }
}

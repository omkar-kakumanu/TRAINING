// 3. Find the Sum of Digits
// Problem Statement
// Given an integer N, find the sum of all its digits.
// Sample Input
// 58321
// Sample Output
// 19


import java.util.Scanner;

public class Problem3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int sum = 0;

        // Extract each digit and add it to sum
        while (n != 0) {

            int digit = n % 10;
            sum = sum + digit;

            n = n / 10;
        }

        System.out.println("Sum of all digits: " + sum);

        sc.close();
    }
}
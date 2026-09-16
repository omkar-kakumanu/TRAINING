// 13. Find the First Digit
// Problem Statement
// Given an integer N, find its first (most significant) digit.
// Sample Input
// 58321
// Sample Output
// 5


import java.util.Scanner;

public class Problem13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        // Keep removing the last digit
        // until only the first digit remains.
        while (n >= 10) {
            n = n / 10;
        }

        System.out.println("The first digit is: " + n);

        sc.close();
    }
}
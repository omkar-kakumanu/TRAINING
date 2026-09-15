// 2. Find the Last Digit
// Problem Statement
// Given an integer N, find and print its last digit.
// Sample Input
// 58321
// Sample Output
// 1


import java.util.Scanner;

public class Problem2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // % 10 gives the last digit
        int lastDigit = Math.abs(n % 10);

        System.out.println("The last digit is: " + lastDigit);

        sc.close();
    }
}

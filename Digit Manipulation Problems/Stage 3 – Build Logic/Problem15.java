// 15. Sum of Even Digits
// Problem Statement
// Find the sum of all even digits in N.
// Sample Input
// 58321
// Sample Output
// 10


import java.util.Scanner;

public class Problem15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int sum = 0;

        while (n != 0) {

            int digit = n % 10;

            // Add only even digits
            if (digit % 2 == 0) {
                sum = sum + digit;
            }

            n = n / 10;
        }

        System.out.println("Sum of all even digits: " + sum);

        sc.close();
    }
}

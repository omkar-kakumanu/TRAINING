// 12. Check Palindrome Number
// Problem Statement
// Print YES if N reads the same forward and backward; otherwise print NO.
// Sample Input
// 121
// Sample Output
// YES


//package Stage 3 – Build Logic;

import java.util.Scanner;

public class Problem12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int reverse = 0;

        n = Math.abs(n);

        while (n != 0) {

            int digit = n % 10;

            reverse = reverse * 10 + digit;

            n = n / 10;
        }

        // Compare original number with reversed number
        if (Math.abs(original) == reverse) {
            System.out.println("The number is a palindrome.");
        } else {
            System.out.println("The number is not a palindrome.");
        }

        sc.close();
    }
}

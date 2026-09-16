// 25. Find the Second Largest Digit
// Problem Statement
// Find the second-largest distinct digit in N. Print -1 if it does not exist.
// Sample Input
// 58321
// Sample Output
// 5

// package Digit Manipulation Problems.Stage 4 – Placement Level;

import java.util.Scanner;

public class Problem25 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        // largest = largest digit found so far
        // secondLargest = second-largest distinct digit found so far
        int largest = -1;
        int secondLargest = -1;

        while (n != 0) {

            int digit = n % 10;

            // If the current digit is greater than largest,
            // move the old largest to secondLargest.
            if (digit > largest) {

                secondLargest = largest;
                largest = digit;

            } 
            // Make sure the digit is distinct from largest
            // before considering it for secondLargest.
            else if (digit > secondLargest && digit != largest) {

                secondLargest = digit;
            }

            n = n / 10;
        }

        // -1 means there is no second-largest distinct digit.
        if (secondLargest == -1) {
            System.out.println("There is no second-largest distinct digit.");
        } else {
            System.out.println("Second-largest distinct digit: " + secondLargest);
        }

        sc.close();
    }
}

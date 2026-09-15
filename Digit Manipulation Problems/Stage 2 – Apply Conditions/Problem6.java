// 6. Find the Smallest Digit
// Problem Statement
// Given an integer N, find the smallest digit present in the number.
// Sample Input
// 58321
// Sample Output
// 1


import java.util.Scanner;

public class Problem6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        // Start with 9 because 9 is the largest possible digit.
        int smallest = 9;

        // Special case for 0
        if (n == 0) {
            smallest = 0;
        } else {

            while (n != 0) {

                int digit = n % 10;

                // Find the smallest digit
                if (digit < smallest) {
                    smallest = digit;
                }

                n = n / 10;
            }
        }

        System.out.println("Smallest digit in the number: " + smallest);

        sc.close();
    }
}

// 10. Count a Given Digit
// Problem Statement
// Given N and digit D, count how many times D occurs in N.
// Sample Input
// 122333 3
// Sample Output
// 3


//package Stage 2 – Apply Conditions;

import java.util.Scanner;

public class Problem10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = Math.abs(sc.nextInt());

        System.out.print("Enter the digit to search for: ");
        int target = sc.nextInt();

        int count = 0;

        // Special case when the number itself is 0
        if (n == 0 && target == 0) {
            count = 1;
        }

        while (n != 0) {

            int digit = n % 10;

            // Compare current digit with target digit
            if (digit == target) {
                count++;
            }

            n = n / 10;
        }

        System.out.println("The digit " + target + " appears " + count + " time(s).");

        sc.close();
    }
}

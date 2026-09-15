// 4. Find the Product of Digits
// Problem Statement
// Given an integer N, find the product of all its digits.
// Sample Input
// 1234
// Sample Output
// 24


import java.util.Scanner;

public class Problem4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        // Product starts with 1 because multiplying by 1
        // does not change the value.
        int product = 1;

        // Special case for number 0
        if (n == 0) {
            product = 0;
        } else {

            while (n != 0) {

                int digit = n % 10;
                product = product * digit;

                n = n / 10;
            }
        }

        System.out.println("Product of all digits: " + product);

        sc.close();
    }
}
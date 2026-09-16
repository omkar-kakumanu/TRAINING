// 14. Difference Between Largest and Smallest Digit
// Problem Statement
// Find the difference between the largest and smallest digits of N.
// Sample Input
// 58321
// Sample Output
// 7


import java.util.Scanner;

public class Problem14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int largest = 0;
        int smallest = 9;

        if (n == 0) {
            largest = 0;
            smallest = 0;
        }

        while (n != 0) {

            int digit = n % 10;

            if (digit > largest) {
                largest = digit;
            }

            if (digit < smallest) {
                smallest = digit;
            }

            n = n / 10;
        }

        int difference = largest - smallest;

        System.out.println("Largest digit: " + largest);
        System.out.println("Smallest digit: " + smallest);
        System.out.println("Difference between largest and smallest digits: " + difference);

        sc.close();
    }
}

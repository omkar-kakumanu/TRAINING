//Neon Number :- Sum of all the digits of square of a number == given number

import java.util.Scanner;
public class NeonNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int number = sc.nextInt();
        
        int square = number * number;
        int sumOfDigits = 0;

        while (square != 0) {
            sumOfDigits += square % 10;
            square /= 10;
        }

        if (sumOfDigits == number) {
            System.out.println(number + " is a Neon Number.");
        } else {
            System.out.println(number + " is not a Neon Number.");
        }

        sc.close();
    }
}

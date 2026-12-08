//SPY :- Sum of all the digits = Product of all the digits [eg 123 :- 1+2+3==1*2*3]

import java.util.Scanner;

public class Spy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        int sum = 0, prod = 1;

        for (; num != 0; num /= 10) {
            sum += num % 10;
            prod *= num % 10;
        }

        System.out.println("Sum of the given Number is: " + sum);
        System.out.println("Product of the given Number is: " + prod);
        System.out.println(sum == prod ? "SPY" : "No");

        sc.close();
    }
}

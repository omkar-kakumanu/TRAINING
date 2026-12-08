import java.util.Scanner;

public class ProductOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number: ");
        int number = sc.nextInt();

        int TotalProductOfTheNumber = 1;
        
        while(number != 0){
            TotalProductOfTheNumber *= number % 10;
            number /= 10;
        }

        System.out.println("Product of the given Number is: " + TotalProductOfTheNumber);

        sc.close();
    }
}

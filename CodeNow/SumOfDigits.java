import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number: ");
        int number = sc.nextInt();

        int TotalSumOfTheNumber = 0;
        
        while(number != 0){
            TotalSumOfTheNumber += number % 10;
            number /= 10;
        }

        System.out.println("Sum of the given Number is: " + TotalSumOfTheNumber);

        sc.close();
    }
}

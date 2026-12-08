import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");

        int number = sc.nextInt();

        int originalNumber = number;
        
        int reverse = 0;

        while( number > 0 ){
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number /= 10;
        }
        
        if(originalNumber == reverse){
            System.out.println(originalNumber + " is Palindrome");
        }
        else{
            System.out.println(originalNumber + " is not Palindrome");
        }

        sc.close();
    }
}

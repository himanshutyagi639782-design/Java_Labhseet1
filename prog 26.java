26. Java Program to Check First and Last Digit of a Five-Digit Number

import java.util.Scanner;

public class FirstLastDigitCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input a five-digit number
        System.out.print("Enter a five-digit number: ");
        int num = sc.nextInt();

        int firstDigit = num / 10000;          // Extract first digit
        int lastDigit = num % 10;              // Extract last digit

        // Check if first and last digits are the same
        if (firstDigit == lastDigit) {
            System.out.println("First and last digits are the same.");
        } else {
            System.out.println("First and last digits are different.");
        }

        sc.close();
    }
}

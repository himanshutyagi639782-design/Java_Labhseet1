28. Java Program to Count Number of Digits

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = Math.abs(num); // Handle negative numbers
        int digits = 0;

        // Count digits
        if (temp == 0) {
            digits = 1;
        } else {
            while (temp != 0) {
                temp /= 10;
                digits++;
            }
        }

        System.out.println("Number of digits: " + digits);

        sc.close();
    }
}

4. Java Program to Convert a Floating-Point Number to an Integer

import java.util.Scanner;

public class FloatToIntConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input a floating-point number
        System.out.print("Enter a floating-point number: ");
        float floatNum = sc.nextFloat();

        // Explicit conversion (type casting) to integer
        int intNum = (int) floatNum;

        // Display original and converted values
        System.out.println("Original float value: " + floatNum);
        System.out.println("Converted integer value: " + intNum);

        sc.close();
    }
}

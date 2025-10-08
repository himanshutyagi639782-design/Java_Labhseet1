5. Java Program to Accept a Character and Print its ASCII Value

import java.util.Scanner;

public class CharToASCII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input a character
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0); // Read first character of input

        // Convert to ASCII
        int asciiValue = (int) ch;

        // Display ASCII value
        System.out.println("ASCII value of '" + ch + "' is: " + asciiValue);

        sc.close();
    }
}

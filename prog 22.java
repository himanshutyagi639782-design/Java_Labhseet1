22. Java Program to Check if a Rectangle is a Square

import java.util.Scanner;

public class RectangleSquareCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input length and breadth
        System.out.print("Enter length: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth: ");
        double breadth = sc.nextDouble();

        // Check if rectangle is a square
        if (length == breadth) {
            System.out.println("It is a square.");
        } else {
            System.out.println("It is a rectangle.");
        }

        sc.close();
    }
}

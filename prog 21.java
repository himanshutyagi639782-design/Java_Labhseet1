21. Java Program to Check if Three Angles Form a Valid Triangle

import java.util.Scanner;

public class TriangleCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input three angles
        System.out.print("Enter first angle: ");
        int angle1 = sc.nextInt();
        System.out.print("Enter second angle: ");
        int angle2 = sc.nextInt();
        System.out.print("Enter third angle: ");
        int angle3 = sc.nextInt();

        // Check if sum of angles is 180
        if (angle1 + angle2 + angle3 == 180) {
            System.out.println("The angles form a valid triangle.");
        } else {
            System.out.println("The angles do not form a valid triangle.");
        }

        sc.close();
    }
}

9. Java Program to Calculate Total, Percentage, and Pass/Fail

import java.util.Scanner;

public class MarksPercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input marks of three subjects
        System.out.print("Enter marks of subject 1: ");
        int sub1 = sc.nextInt();
        System.out.print("Enter marks of subject 2: ");
        int sub2 = sc.nextInt();
        System.out.print("Enter marks of subject 3: ");
        int sub3 = sc.nextInt();

        // Calculate total and percentage
        int total = sub1 + sub2 + sub3;
        double percentage = total / 3.0;

        // Check pass/fail (>=40% in all subjects)
        if (sub1 >= 40 && sub2 >= 40 && sub3 >= 40) {
            System.out.println("Total: " + total);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Result: Pass");
        } else {
            System.out.println("Total: " + total);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Result: Fail");
        }

        sc.close();
    }
}

20. Java Program to Check Marriage Eligibility

import java.util.Scanner;

public class MarriageEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input age and gender
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.print("Enter your gender (M/F): ");
        char gender = sc.next().toUpperCase().charAt(0);

        // Nested if-else to check eligibility
        if (gender == 'M') {
            if (age >= 21) {
                System.out.println("You are eligible for marriage.");
            } else {
                System.out.println("You are not eligible for marriage.");
            }
        } else if (gender == 'F') {
            if (age >= 18) {
                System.out.println("You are eligible for marriage.");
            } else {
                System.out.println("You are not eligible for marriage.");
            }
        } else {
            System.out.println("Invalid gender input.");
        }

        sc.close();
    }
}

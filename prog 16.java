16. Java Program to Calculate Tax Based on Salary

import java.util.Scanner;

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input salary
        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

        double tax;

        // Calculate tax based on slabs
        if (salary <= 250000) {
            tax = 0;
        } else if (salary <= 500000) {
            tax = (salary - 250000) * 0.05;
        } else if (salary <= 1000000) {
            tax = (250000 * 0.05) + (salary - 500000) * 0.20;
        } else {
            tax = (250000 * 0.05) + (500000 * 0.20) + (salary - 1000000) * 0.30;
        }

        System.out.println("Salary: " + salary);
        System.out.println("Income Tax: " + tax);

        sc.close();
    }
}

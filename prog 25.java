25. Java Program to Perform Logical Operation Based on Operator

import java.util.Scanner;

public class LogicalOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two boolean values (0 = false, 1 = true)
        System.out.print("Enter first boolean (0 or 1): ");
        int a = sc.nextInt();
        System.out.print("Enter second boolean (0 or 1): ");
        int b = sc.nextInt();

        // Convert integers to boolean
        boolean bool1 = (a != 0);
        boolean bool2 = (b != 0);

        // Input logical operator
        System.out.print("Enter logical operator (& for AND, | for OR, ^ for XOR): ");
        char operator = sc.next().charAt(0);

        // Perform logical operation
        boolean result;
        if (operator == '&') {
            result = bool1 && bool2;
        } else if (operator == '|') {
            result = bool1 || bool2;
        } else if (operator == '^') {
            result = bool1 ^ bool2;
        } else {
            System.out.println("Invalid operator.");
            sc.close();
            return;
        }

        System.out.println("Result: " + result);

        sc.close();
    }
}

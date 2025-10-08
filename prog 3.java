3. Java Program to Demonstrate Relational Operators

import java.util.Scanner;

public class RelationalOperatorsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Compare numbers using relational operators
        System.out.println("Is num1 equal to num2? " + (num1 == num2));
        System.out.println("Is num1 not equal to num2? " + (num1 != num2));
        System.out.println("Is num1 greater than num2? " + (num1 > num2));
        System.out.println("Is num1 less than num2? " + (num1 < num2));
        System.out.println("Is num1 greater than or equal to num2? " + (num1 >= num2));
        System.out.println("Is num1 less than or equal to num2? " + (num1 <= num2));

        sc.close();
    }
}


import java.util.Scanner;

public class Calculator {

    // Function for Addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Function for Subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Function for Multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Function for Division
    public static double divide(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== BASIC CALCULATOR =====");

        // Take input from user
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Display operation menu
        System.out.println("\nSelect Operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");

        System.out.print("Enter your choice (1-4): ");
        int choice = sc.nextInt();

        // Perform operation using functions
        switch (choice) {

            case 1:
                System.out.println("Result = " + add(num1, num2));
                break;

            case 2:
                System.out.println("Result = " + subtract(num1, num2));
                break;

            case 3:
                System.out.println("Result = " + multiply(num1, num2));
                break;

            case 4:
                if (num2 != 0) {
                    System.out.println("Result = " + divide(num1, num2));
                } else {
                    System.out.println("Error: Cannot divide by zero!");
                }
                break;

            default:
                System.out.println("Invalid choice! Please select 1 to 4.");
        }

        sc.close();
    }
}

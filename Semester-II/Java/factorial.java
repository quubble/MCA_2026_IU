
import java.util.Scanner;

public class Factorial {

    // Recursive function to calculate factorial
    public static long factorial(int n) {

        // Base condition
        if (n == 0 || n == 1) {
            return 1;
        }

        // Recursive call
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check for negative number
        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else if (num > 20) {
            System.out.println("Please enter a number between 0 and 20.");
        } else {

            // Call recursive function
            long result = factorial(num);

            // Display result
            System.out.println("Factorial of " + num + " = " + result);
        }

        sc.close();
    }
}

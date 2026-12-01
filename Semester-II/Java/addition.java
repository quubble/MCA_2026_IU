
import java.util.Scanner;

public class Addition {

    // User-defined method to add three numbers
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();

        // Call addition method
        int result = add(num1, num2, num3);

        // Display result
        System.out.println("Addition of three numbers = " + result);

        // Close Scanner
        sc.close();
    }
}

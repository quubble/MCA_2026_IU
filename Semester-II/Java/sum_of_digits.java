
import java.util.Scanner;

public class SumOfDigits {

    // User-defined function to calculate sum of digits
    public static int sumDigits(int num) {

        int sum = 0;

        while (num != 0) {

            // Get last digit
            int digit = num % 10;

            // Add digit to sum
            sum = sum + digit;

            // Remove last digit
            num = num / 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Call function
        int result = sumDigits(num);

        // Display result
        System.out.println("Sum of digits = " + result);

        sc.close();
    }
}

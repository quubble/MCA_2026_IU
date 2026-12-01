
import java.util.Scanner;

public class Palindrome {

    // User-defined function to check palindrome
    public static boolean isPalindrome(int num) {

        int originalNum = num;
        int reverse = 0;

        while (num > 0) {

            // Extract last digit
            int digit = num % 10;

            // Reverse the number
            reverse = (reverse * 10) + digit;

            // Remove last digit
            num = num / 10;
        }

        // Compare original and reversed number
        return originalNum == reverse;
    }

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Call function
        if (num >= 0 && isPalindrome(num)) {

            System.out.println(num + " is a Palindrome Number.");

        } else {

            System.out.println(num + " is not a Palindrome Number.");
        }

        sc.close();
    }
}



/*
Note: Remember this important core logic for palindrome number programs:

java-lang

int digit = num % 10;
reverse = reverse * 10 + digit;
num = num / 10;
*/
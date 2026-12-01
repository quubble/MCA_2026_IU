
import java.util.Scanner;

public class MultiplicationTable {

    // User-defined function to print multiplication table
    public static void printTable(int num) {

        for (int i = 1; i <= 10; i++) {

            System.out.println(num + " x " + i + " = " + (num * i));

        }
    }

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Call multiplication table function
        printTable(num);

        // Close Scanner
        sc.close();
    }
}

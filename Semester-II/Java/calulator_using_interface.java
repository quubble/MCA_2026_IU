
import java.util.Scanner;

// Creating an interface
interface Calculator {
    void add(int a, int b);
    void subtract(int a, int b);
    void multiply(int a, int b);
    void divide(int a, int b);
}

// Implementing the interface
class MyCalculator implements Calculator {

    public void add(int a, int b) {
        System.out.println("Addition = " + (a + b));
    }

    public void subtract(int a, int b) {
        System.out.println("Subtraction = " + (a - b));
    }

    public void multiply(int a, int b) {
        System.out.println("Multiplication = " + (a * b));
    }

    public void divide(int a, int b) {
        if (b != 0) {
            System.out.println("Division = " + ((double) a / b));
        } else {
            System.out.println("Cannot divide by zero!");
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MyCalculator obj = new MyCalculator();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        obj.add(a, b);
        obj.subtract(a, b);
        obj.multiply(a, b);
        obj.divide(a, b);

        sc.close();
    }
}

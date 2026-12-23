// perform the summmation of digits using arraylist in java collection

// find the smallest and the lasgest numbers in java collections using arraylist


import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        ArrayList<Integer> digits = new ArrayList<>();

        int sum = 0;

        while (num > 0) {
            int digit = num % 10;

            digits.add(digit);

            sum = sum + digit;

            num = num / 10;
        }
        
        Collections.reverse(digits);

        System.out.println("Digits: " + digits);
        System.out.println("Sum of digits: " + sum);

        sc.close();
    }
}

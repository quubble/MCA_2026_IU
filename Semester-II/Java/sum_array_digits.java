public class Main {
    public static void main(String[] args) {

        int[] arr = {12, 34, 56, 78};

        for (int i = 0; i < arr.length; i++) {

            int num = arr[i];
            int sum = 0;

            while (num > 0) {
                int digit = num % 10;
                sum = sum + digit;
                num = num / 10;
            }

            System.out.println("Sum of digits of " + arr[i] + " = " + sum);
        }
    }
}
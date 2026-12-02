import java.util.Scanner;

class Fibonacci
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, a = 0, b = 1, c;

        System.out.println("Enter number of terms:");
        n = sc.nextInt();

        System.out.println("Fibonacci Series:");

        for(int i = 1; i <= n; i++)
        {
            System.out.print(a + " ");

            c = a + b;
            a = b;
            b = c;
        }

        sc.close();
    }
}
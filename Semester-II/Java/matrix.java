import java.util.Scanner;

class Matrix
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];
        int b[][] = new int[2][2];
        int sum[][] = new int[2][2];

        System.out.println("Enter elements of first matrix:");

        for(int i = 0; i < 2; i++)
        {
            for(int j = 0; j < 2; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of second matrix:");

        for(int i = 0; i < 2; i++)
        {
            for(int j = 0; j < 2; j++)
            {
                b[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < 2; i++)
        {
            for(int j = 0; j < 2; j++)
            {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Sum of two matrices:");

        for(int i = 0; i < 2; i++)
        {
            for(int j = 0; j < 2; j++)
            {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}



/*
 * MATRIX ADDITION (2 x 2)
 *
 * - a[][] stores the first matrix.
 * - b[][] stores the second matrix.
 * - sum[][] stores the addition result.
 *
 * IMPORTANT LOGIC:
 * - Outer loop (i) controls rows.
 * - Inner loop (j) controls columns.
 * - i = 0 represents the first row.
 * - i = 1 represents the second row.
 * - j = 0 represents the first column.
 * - j = 1 represents the second column.
 *
 * MATRIX ADDITION FORMULA:
 * sum[i][j] = a[i][j] + b[i][j];
 *
 * - Elements at the same positions are added.
 * - Both matrices must have the same dimensions.
 */

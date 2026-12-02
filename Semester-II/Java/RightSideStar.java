import java.util.Scanner;

public class RightSideStar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {

            // Print spaces
            for (int j = 1; j <= rows - i; j++) {
                System.out.print("  ");
            }

            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }
}




/*
 * DIFFERENCE BETWEEN RIGHT-ALIGNED AND LEFT-ALIGNED STAR PATTERNS
 *
 * LEFT-ALIGNED:
 * - No space loop is required.
 * - Stars start printing from the left side.
 * - Inner loop condition: j <= i
 *
 * RIGHT-ALIGNED:
 * - Space loop is required.
 * - Stars move towards the left in each new row.
 * - Space loop condition: j <= rows - i
 * - Star loop condition: j <= i
 *
 * IMPORTANT LOGIC:
 * - Outer loop (i)  : Controls the number of rows.
 * - Inner loop (j)  : Controls the number of stars.
 * - j <= i          : Increases stars in every row.
 * - rows - i        : Decreases spaces in every row.
 */

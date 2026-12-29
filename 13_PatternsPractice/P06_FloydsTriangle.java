/* Floyd's Triangle
1
2 3
4 5 6
7 8 9 10 */
public class P06_FloydsTriangle {
    public static void main(String[] args) {
    int n = 4;
        int num = 1; // Lives outside the loops so it never resets

        // Outer loop: controls the 4 rows
        for (int i = 1; i <= n; i++) {

            // Inner loop: prints 'i' numbers on row 'i'
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++; // Move to the next number
            }

            // Drop to the next line after finishing the row
            System.out.println();
        }
    }
}

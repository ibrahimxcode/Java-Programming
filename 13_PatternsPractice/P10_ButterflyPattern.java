/* Butterfly Pattern (n = 4)
*      *
**    **
***  ***
********
********
***  ***
**    **
*      * */
public class P10_ButterflyPattern {
    public static void main(String[] args) {
        int n = 4;

        // TOP HALF: rows 1 to n
        for (int i = 1; i <= n; i++) {
            // 1. Left wing stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // 2. Middle spaces
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // 3. Right wing stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println(); // Move to next line
        }

        // BOTTOM HALF: exact same inner loops, just i going backwards from n down to 1
        for (int i = n; i >= 1; i--) {
            // 1. Left wing stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // 2. Middle spaces
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // 3. Right wing stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println(); // Move to next line
        }
    }
}

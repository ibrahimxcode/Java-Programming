/*Take a size n (like 5) and print a hollow square made of *.
 The outer border should be stars, 
 and the inside should be empty spaces. */
 /* *****
    *   *
    *   *
    *   *
    ***** */
public class Hard {
    public static void main(String[] args) {
        int n = 10; // Change this to 8 or 10 and the whole box scales automatically

        // 1. Outer loop: handles the ROWS (top to bottom)
        for (int i = 1; i <= n; i++) {

            // 2. Inner loop: handles the COLUMNS (left to right)
            for (int j = 1; j <= n; j++) {

                // 3. Border check: are we on any of the 4 outer walls?
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            // 4. Press "Enter" after finishing all columns in the current row
            System.out.println();
        }
    }
}
/*When i = 2 (Row 2): The inner loop runs j from 1 to 5 again:

j = 1: j == 1 is true -> prints *

j = 2: all 4 checks are false -> prints  

j = 3: all 4 checks are false -> prints  

j = 4: all 4 checks are false -> prints  

j = 5: j == n is true -> prints *

Result for Row 2: *   *, then System.out.println() moves to Row 3.

Rows 3 and 4 do the exact same thing as Row 2.*/
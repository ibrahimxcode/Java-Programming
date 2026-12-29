/*Centered Star Pyramid/ Full Pyramid
    *
   ***
  ******
 ********
********** */
public class P08_FullPyramid {
    public static void main(String[] Args)
    {
        int n = 5;
        for (int i = 1; i <= n; i++)
            {
                // Print spaces
                for (int j = 1; j <= n - i; j++) 
                    {
                        System.out.print(" ");
                    }
                // Print stars
                for (int j = 1; j <= 2 * i - 1; j++)
                    {
                        System.out.print("*");
                    }
                System.out.println();
        }
    }
}


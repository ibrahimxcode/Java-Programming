/*RightAlignedTriangle.java
Pattern output:
        *
      * *
    * * *
  * * * *
* * * * * */
public class P07_RightAlignedTriangle {
    public static void main(String[] Args)
    {
        int n = 5;
        for(int i = 1 ; i<=n;i++)
        {
            //Print space decreasing wise
            for(int j = 1; j <= n-i+1;j++)
            {
                System.out.print(" ");
            }
            //Print Star's Eaqual to i
            for(int j = 1; j <= i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

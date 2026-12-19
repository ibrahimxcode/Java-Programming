/*Take a number n from the user and calculate two separate totals:
 the sum of all even numbers and the sum of all odd numbers from 1 to n.
  Print both results at the end. */
import java.util.Scanner;
public class Medium {
    public static void main(String[] Args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number:-");
        int n = sc.nextInt();
        int EvenTotal = 0, OddTotal = 0;

        for(int i = 1; i<=n; i++)
        {
            if(i % 2 == 0)
            {
                EvenTotal += i;
            }
            else{ OddTotal += i;}
        }
        System.out.println("Sum of all Even Number :-"+EvenTotal);
        System.out.println("Sum of all Odd Number :-"+OddTotal);
        sc.close();
    }
}

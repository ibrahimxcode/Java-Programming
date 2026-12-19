/*Q:-Take an integer n from the user using Scanner 
and print its multiplication table from 1 to 10 
(for example, 5 x 1 = 5 up to 5 x 10 = 50). */
import java.util.Scanner;
public class Easy {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("+++++++++++++++++Welcome to Table World++++++++++++++++\n");
        System.out.print("Enter Which Table Do You Want:-");
        int T = sc.nextInt();
        for(int i = 1; i <= 10; i++)
        {
            System.out.printf("\n %d X %d = %d\n", T, i, (T*i));
        }
        System.out.println("Here is you're Desire Table, viste again!");
        sc.close();
    }
}

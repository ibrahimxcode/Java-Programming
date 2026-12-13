// Write a program to print whether a number 
// is even or odd, also take input from the user.
import java.util.Scanner;
public class EvenOrOdd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number Here :-");
        int N = sc.nextInt();

        if(N % 2 == 0)
        {
            System.out.println("Given Number is Even!");
        }
        else
        {
            System.out.println("Given Number is Odd");
        }
        sc.close();
    }
}

/*Q:CLI Mini Calculator
Display a menu: 1. Add, 2. Subtract, 3. Multiply, 4. Exit. 
Ask the user for their choice and two numbers, print the answer, 
and keep showing the menu until they pick 4. */
import java.util.Scanner;
public class Medium {
    public static void main(String[] Args)
    {
        Scanner sc = new Scanner(System.in);
        int N1, N2, M;
        do{
            System.out.println("1.Addition");
            System.out.println("2.Subtraction");
            System.out.println("3.Multiplication");
            System.out.println("4.Exit");
            System.out.print("Enter You're Choice:-");
            M = sc.nextInt();
            if (M == 4) { System.out.println("Thank you..."); break;}
            else if(M >= 1 && M <= 3)
            {   System.out.print("Enter First Number:-\n");
                N1 = sc.nextInt();
                System.out.print("Enter Second Number:-\n");
                N2 = sc.nextInt();
                if(M == 1) {System.out.printf("Addition of %d and %d is :- %d\n", N1, N2, (N1+N2));}
                else if(M == 2) {System.out.printf("Subtraction of %d and %d is :- %d\n", N1, N2, (N1-N2));}
                else {System.out.printf("Multiplication of %d and %d is :- %d\n", N1, N2, (N1*N2));}
            }
             else{System.out.println("Invaild Value!");}
        }
        while(M != 4);
        sc.close();
    }
}

// Take 2 numbers as input and print the largest number.import java.util.Scanner;

import java.util.Scanner;

public class LargestOf2 {
        public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers separated by a space: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        if(num1>num2)
        {
            System.out.printf("Number %d is Largest !", num1);
        }
        else{System.out.printf("Number %d is Largest !", num2);}
        sc.close();
    }
    
}

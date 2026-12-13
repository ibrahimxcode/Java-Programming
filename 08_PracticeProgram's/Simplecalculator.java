// Take in two numbers and an operator (+, -, *, /, %)
//  and calculate the value. (Use if conditions)
import java.util.Scanner;
public class Simplecalculator {
        public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers separated by a space: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.print("Enter Which Operation do you want [+,-,*,/,%]:-");
        char OP = sc.next().charAt(0);
        
        if(OP == '+'){System.out.printf("Result = %d%n",num1+num2);}//Addition of num1 + num2
        else if(OP == '-' ){System.out.printf("Result = %d%n",num1-num2);}//Subtraction of num1 -num2
        else if(OP == '*' ){System.out.printf("Result = %d%n",num1*num2);}//Multiplication of num1 * num2
        else if(OP == '/' )
            {
                if(num2 == 0){System.out.println("Zero Divsion Error occurs !");}
                System.out.printf("Result = %d%n",num1/num2);
            }//Division of num1 / num2
        else if(OP == '%' ){System.out.printf("Result = %d%n",num1%num2);}//Remainder of num1 % num2
        else{System.out.print("Invaild Choice !");}
        sc.close();
    }
    
}

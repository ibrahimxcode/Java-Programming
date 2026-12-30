// Program: Calculate Total Marks and Percentage
/*Question: Write a Java program to create a method that accepts marks of three subjects,
calculates total marks and percentage, and displays the result. */
import java.util.Scanner;
public class Hard {
    static void Result(int S1, int S2, int S3)
    {
        int T = S1+S2+S3;
        System.out.printf("Total :- %d",T);
        float P = (T / 300.0f) * 100;
        System.out.printf("\nPercentage:- %.2f", P);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Subject Marks:-");
        int S1 = sc.nextInt();
        System.out.print("\nEnter Second Subject Marks:-");
        int S2 = sc.nextInt();
        System.out.print("\nEnter Third Subject Marks:-");
        int S3 = sc.nextInt();

        Result(S1, S2, S3);
        sc.close();
    }
}

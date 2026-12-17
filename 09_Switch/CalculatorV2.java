import java.util.Scanner;

public class CalculatorV2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;
        double num1, num2;
        char continueChoice;

        System.out.println("=========================== Welcome To Advanced Calculator ===========================");

        do {
            System.out.print("Enter Number 1: ");
            num1 = sc.nextDouble();

            System.out.print("Enter Number 2: ");
            num2 = sc.nextDouble();

            System.out.println("\n+++++++++++++++++++ Mathematical Operations +++++++++++++++++++");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Remainder");
            System.out.println("------------------- Please Let Us Know Your Choice -------------------");

            System.out.print("Enter your choice: ");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.printf("Result = %.2f%n", num1 + num2);
                    break;
                case 2:
                    System.out.printf("Result = %.2f%n", num1 - num2);
                    break;
                case 3:
                    System.out.printf("Result = %.2f%n", num1 * num2);
                    break;
                case 4:
                    if (num2 != 0) {
                        System.out.printf("Result = %.2f%n", num1 / num2);
                    } else {
                        System.out.println("Cannot divide by zero!");
                    }
                    break;
                case 5:
                    if (num2 != 0) {
                        System.out.printf("Result = %.2f%n", num1 % num2);
                    } else {
                        System.out.println("Cannot find remainder with zero!");
                    }
                    break;
                default:
                    System.out.println("!!!!!!!!!!!!!!!!!! Invalid Choice !!!!!!!!!!!!!!!!!!");
            }

            System.out.print("\nDo You Want To Continue (Y/N): ");
            continueChoice = sc.next().charAt(0);
            System.out.println();

        } while (continueChoice == 'Y' || continueChoice == 'y');

        System.out.println("Thanks for using the calculator!");
        sc.close();
    }
}
/* Parameters in Java are variables declared inside the method parentheses that receive values when the method is called. */
/*  Syntax:-
static void methodName(dataType parameterName) 
    {
        // Statements
    } */
public class Syntax {
    public static void main(String[] args) 
    {

        // Calling method and passing value 10
        display(10);

    }

    // Method with one parameter
    static void display(int num) 
    {

        System.out.println("Number is: " + num);

    }
}

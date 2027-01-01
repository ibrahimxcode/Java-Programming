/* Varargs (Variable Arguments) in Java is a feature that allows a method to accept a variable number of arguments of the same data type.

In simple words, we can pass 0, 1, 2 or more arguments to a single method.
2. Syntax
static void methodName(dataType... variableName) {

    // Statements

} */
public class P03_Varargs {
    public static void main(String[] args) {

        add(10, 20);

        add(10, 20, 30);

        add(10, 20, 30, 40);

    }

    static void add(int... numbers) {

        int sum = 0;

        for (int n : numbers) {

            sum = sum + n;

        }

        System.out.println("Addition: " + sum);

    }
}

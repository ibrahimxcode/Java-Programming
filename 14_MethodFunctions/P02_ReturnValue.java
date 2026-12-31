/* If you want the method to return a value you can use primitive data types (such as int, char etc)
istead of void and use the return keyword inside the method */
/* static returnType methodName(parameters) {

    // Statements

    return value;
} */
public class P02_ReturnValue {
    public static void main(String[] args) {

        int result = add(10, 20);

        System.out.println("Addition: " + result);

    }

    static int add(int a, int b) {

        return a + b;

    }
}


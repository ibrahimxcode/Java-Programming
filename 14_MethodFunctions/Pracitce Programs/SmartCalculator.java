/*Question 2: Medium
Intermediate

Smart Calculator

Create a calculator using Java methods.

Requirements:
1. Create an overloaded method named add():
   - Accept 2 integers.
   - Accept 3 integers.
   - Accept 2 double values.
2. Create a method named multiply() using varargs that can multiply any number of integers.
3. Create a method named subtract() that accepts 2 integers and returns their difference.
4. Display the results by calling these methods from main().
Expected output:
Addition (2 numbers): 30
Addition (3 numbers): 60
Addition (double): 15.5
Multiplication: 120
Subtraction: 20 */
public class SmartCalculator {
    static int add(int x, int y)
    {
        return x + y;
    }
    static int add(int x, int y, int z)
    {
        return x+y+z;
    }
    static double add(double x, double y)
    {
        return x+y;
    }
    static int multiply(int...Number)
    {
        int multiply = 1;
        for(int n : Number)
        {
            multiply = multiply * n ;
        }
        return multiply;
    }
    static int subtract(int x , int y)
    {
        return x - y;
    }
    public static void main(String[] args) {
        int add1 = add(5, 4);
        System.out.println("Addition (2 numbers) :"+ add1);
        int add2 = add(3, 5, 7);
        System.out.println("Addition (3 numbers) :"+ add2);
        double add3 =add(8.40,5.40);
        System.out.println("Addition (Double) :"+ add3);
        int multiply = multiply(6, 5, 4, 3, 2, 1);
        System.out.println("Multiplicaiton (N numbers) :"+ multiply);
        int Subtraction = subtract(5,4);
        System.out.println("Subtraction :"+Subtraction);
    }
}

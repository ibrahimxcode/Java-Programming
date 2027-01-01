/* With method overloading, multiple methods can have the same name with different parameters: */
public class P04_MethodOverloading {
    static int sum(int x, int y){
        return x + y;
    }
    static double sum(double x, double y)
    {
        return x + y;
    }
    public static void main(String[] Args)
    {
        int integersum = sum(10, 20);
        double doublesum = sum(10.50, 20.50);
        System.out.println("Addition :-"+integersum);
        System.out.println("Addition :-"+doublesum);
    }
}

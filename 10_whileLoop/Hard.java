/*Q:Take an integer and check if it is an Armstrong number. 
That means the sum of each digit raised to the power of the total number of digits equals the original number 
(for example, 153 has 3 digits, and 1³ + 5³ + 3³ = 1 + 125 + 27 = 153). */
public class Hard {
    public static void main(String[] args)
    {
        int num = 153;
        int temp = num;
        int store = 0;
        while(num != 0)
        {
            int remainder = num % 10;
            store += (remainder*remainder*remainder);
            num /= 10; 
        }
        if(temp == store)
        {
            System.out.printf("Number %d is Armstrong Number .\n", temp);
        }
        else
        {
            System.out.printf("Number %d Not an Armstrong Number !\n", temp);
        }
    }
}

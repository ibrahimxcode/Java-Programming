/*Q:-Take a positive integer (like 48291) and count how many digits it has 
without converting it to a String. (Hint: keep dividing the number by 10 until it hits 0.)*/
public class Easy {
    public static void main(String[] args) {
        int num = 89998;
        int count = 0;
        while(num != 0)
        {
            num /= 10;
            count++;
        }
        System.out.println("Total Digit Are:-"+ count);
    }
}

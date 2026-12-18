/*Q:Take an integer (like 1234) and reverse it using math to get 4321. Bonus challenge:
 check if the original numberis a palindrome (reads the same forward and backward, like 1221). */
public class Medium {
    public static void main(String[] args) {
        int num = 89998;
        int temp = num;
        int reverse = 0;
        while(num != 0)
        {
            int reminder = num % 10;//to take last number
            reverse = reverse * 10 + reminder;// to store it backward (0*10+8=8, 8*10+9=89)
            num /= 10;//remove the last digit
        }
         if(reverse == temp)
         {
             System.out.printf("Number %d is Palindrom", temp);
         }
         else
         {
             System.out.printf("Number %d is Not Palidrom", temp);
         }
    }
}

/*Q:Number Guessing Game
Generate a random number between 1 and 100 using Math.random(). 
Let the user keep guessing, tell them "Too high" or "Too low" after each try, 
and count their total attempts until they nail the exact number. */
import java.util.Scanner;
public class Hard {
    public static void main(String[] Args)
    {
        Scanner sc = new Scanner(System.in);
        int attem = 0,  guess = (int)(Math.random() * 100) + 1, UGN;//UGN-User Guess Number.
        /*Math.random() gives you a random decimal between 0.0 and 0.999.... 
        To turn that into a whole number from 1 to 100 we are doing Narrow type casting here */
        System.out.println("!!!!!!!!-Welcome to Guessing Game-!!!!!!!!!!!");
        do{
            attem++;
            System.out.printf("You're Attemp = %d\n", attem);
            System.out.print("Guess The Number:-");
            UGN = sc.nextInt();
            if(UGN == guess)
            {
                System.out.printf("You're a Genius! Won in %d attempts!", attem);
                System.out.println("Aura 9999++");
            }
            else if( UGN > guess)
            {
                System.out.println("Too High ! Try Again");
            }
            else
            {
                System.out.println("Too Low ! Try Again");
            }
        }
        while(UGN != guess);
        System.out.println("Thank you visit Again");
        sc.close();
    }
}

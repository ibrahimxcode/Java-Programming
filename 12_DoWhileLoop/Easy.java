/*Q:Password Gatekeeper
Set a hardcoded secret password (like "java123"). 
Keep asking the user to type the password until they get it right. 
Once it matches, print "Access Granted" and stop the loop. */
import java.util.Scanner;
public class Easy {
    public static void main(String[] Args)
    {
        Scanner sc = new Scanner(System.in);
        String DHS = "Axiom0101", DHS_UN;
        System.out.print("Eneter User Name:- ");
        String UN = sc.nextLine();

        do{
            System.out.print("Enter DHS Password :-");
            DHS_UN = sc.nextLine();
            if(DHS_UN.equals(DHS))//Here we use .equals function of String to 
            // check whether both string have same context rather then useing == becuase it only check size;
            {
                System.out.println("Access Granted !");
                System.out.println("Weclom Back Sir/Ma'am");
            }
            else
            {
                System.out.println("⚠️ Invaild DHS Password ⚠️");
            }
        }
        while(!DHS_UN.equals(DHS));//And we run this do-while loop until user type wrong password.
        sc.close();
    }
}

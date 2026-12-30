// Program: Display Student Details Using Parameters
public class Easy {
    static void Display(String Sname, char Div, int RN)
    {
        System.out.println("Student Name :- "+Sname);
        System.out.println("Student Division :- "+Div);
        System.out.println("Student Roll No :- "+RN);
    }
    public static void main(String[] Args)
    {
        String Sname = "ibrahim MohammadHanif Fakir";
        char Div = 'B';
        int RN = 28;
        Display(Sname, Div, RN);
    }
}

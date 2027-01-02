/* uestion 1: Easy
Beginner

Student Grade Calculator

Write a Java program that calculates a student's total marks and percentage using methods.

Requirements:
- Create a method calculateTotal() that accepts marks of 5 subjects and returns their sum.
- Create a method calculatePercentage() that accepts total marks and maximum marks and returns the percentage.
- Create a method displayResult() that displays the total and percentage.
Expected output:
Total Marks: 425
Percentage: 85.0% */
public class StudentGradeCalculator {
    static int calculateTotal(int...Marks)
    {
        int Sum = 0;
        for(int n : Marks)
        {
            Sum += n;
        }
        return Sum;
    }
    static double calculatePercentage(int Total)
    {
        double Percentage = (Total / 500.0f)*100;
        return Percentage;
    }
    static void displayResult(int Total, double Percentage)
    {
        System.out.printf("\n Student Total Marsk :- %d", Total);
        System.out.printf("\n Student Percentage :- %.2f", Percentage);
    }
    public static void main(String[] args) {
        int Java = 90, Php = 80, Python = 70, C = 60, MYSQL = 50;
        System.out.println("-:Here is Result:-");
        int Total = calculateTotal(Java, Php, Python, C, MYSQL);
        double Percentage = calculatePercentage(Total);
        displayResult(Total, Percentage);
    }
}

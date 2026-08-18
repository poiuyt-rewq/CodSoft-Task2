import java.util.*;
public class StudentGradeCalculator
 {
    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("===== Student Grade Calculator =====");
        System.out.print("Enter marks in Maths: ");
        int maths = sc.nextInt();
        System.out.print("Enter marks in English: ");
        int english = sc.nextInt();
        System.out.print("Enter marks in Science: ");
        int science = sc.nextInt();
        System.out.print("Enter marks in Computer: ");
        int computer = sc.nextInt();
        System.out.print("Enter marks in Hindi: ");
        int hindi = sc.nextInt();
        int total = maths + english + science + computer + hindi;
        double percentage = total / 5.0;
        char grade;
        if (percentage >= 90) 
            grade = 'A';
        else if (percentage >= 80) 
            grade = 'B';
         else if (percentage >= 70) 
            grade = 'C';
        else if (percentage >= 60) 
            grade = 'D';
         else 
            grade = 'F';
        System.out.println("\n----- Result -----");
        System.out.println("Total Marks: " + total + " / 500");
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
    }
}
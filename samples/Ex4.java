import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); // create scanner object

        // initialize variables
        String studentName;
        double midtermGrade, finalsGrade, studentGrade;

        // ask for input values
        System.out.printf("What is your name? ");
        studentName = in.nextLine();
        System.out.printf("Enter your midterm grade (0-100): ");
        midtermGrade = in.nextDouble();
        System.out.printf("Enter your finals grade (0-100): ");
        finalsGrade = in.nextDouble();
        in.close();

        // compute/process the result
        studentGrade = (midtermGrade*0.50) + (finalsGrade*0.50);

        // output the result
        System.out.printf("%s, with your midterm grade of %.2f and finals grade of %.2f, your final computed grade is %.2f%n", studentName, midtermGrade, finalsGrade, studentGrade);
    }
}

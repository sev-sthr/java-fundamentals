import java.util.Scanner;

public class LabExerIf2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // initialize necessary variables
        int midtermGrade, longExam1, longExam2, shortQuiz1, shortQuiz2, shortQuiz3;
        double avgLongExam, avgShortQuizzes, studentGrade;

        // ask for input student scores
        System.out.println("Computing for the student's grade...");
        System.out.print("Enter your Midterm Exam Grade: ");
        midtermGrade = in.nextInt();
        System.out.print("Enter your Long Exam 1 grade: ");
        longExam1 = in.nextInt();
        System.out.print("Enter your Long Exam 2 grade: ");
        longExam2 = in.nextInt();
        System.out.print("Enter your Short Quiz 1 grade: ");
        shortQuiz1 = in.nextInt();
        System.out.print("Enter your Short Quiz 2 grade: ");
        shortQuiz2 = in.nextInt();
        System.out.print("Enter your Short Quiz 3 grade: ");
        shortQuiz3 = in.nextInt();
        in.close();

        // process grades
        avgLongExam = (longExam1 + longExam2) / 2;
        avgShortQuizzes = (shortQuiz1 + shortQuiz2 + shortQuiz3) / 3;

        // formula: midterm = 40%, longexam = 30% & shortquizzes = 30%
        studentGrade = (midtermGrade * 0.40) + (avgLongExam * 0.30) + (avgShortQuizzes * 0.30);

        // display output
        System.out.printf("\nAverage of 2 Long Exams: %.2f%n", avgLongExam);
        System.out.printf("Average of 3 Short Quizzes: %.2f%n", avgShortQuizzes);
        System.out.printf("Your grade is: %.2f%n", studentGrade);

        // conditional statement (ternary-operator) for checking if the student passed, only if grade >= 75
        System.out.printf((studentGrade >= 75) ? "Congrats! You PASSED!" : "You FAILED...");
    }
}

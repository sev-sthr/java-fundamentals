import java.util.Scanner;

public class LabExerIf9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String studentName;
        double midtermGrade, minorB, finalExam, finalGrade, finalGradeEquivalent;

        System.out.println("Computing for the final grade of a student...");

        // get student information and grades
        System.out.print("Student's Name: ");
        studentName = in.nextLine();
        System.out.print("Midterm Grade: ");
        midtermGrade = in.nextDouble();
        System.out.print("Minor B: ");
        minorB = in.nextDouble();
        System.out.print("Final Exam: ");
        finalExam = in.nextDouble();
        in.close();

        // formula: midterm (30%) + minor b (10%) + final exam (60%)
        finalGrade = (midtermGrade * 0.30) + (minorB * 0.10) + (finalExam * 0.60);

        // determine grade equivalent based on final grade
        if (finalGrade >= 98 && finalGrade <= 100) {
            finalGradeEquivalent = 4.00;  // 98-100 = 4.00
        } else if (finalGrade >= 95) {
            finalGradeEquivalent = 3.75;  // 95-97 = 3.75
        } else if (finalGrade >= 92) {
            finalGradeEquivalent = 3.50;  // 92-94 = 3.50
        } else if (finalGrade >= 89) {
            finalGradeEquivalent = 3.25;  // 89-91 = 3.25
        } else if (finalGrade >= 86) {
            finalGradeEquivalent = 3.00;  // 86-88 = 3.00
        } else if (finalGrade >= 83) {
            finalGradeEquivalent = 2.75;  // 83-85 = 2.75
        } else if (finalGrade >= 80) {
            finalGradeEquivalent = 2.50;  // 80-82 = 2.50
        } else if (finalGrade >= 77) {
            finalGradeEquivalent = 2.25;  // 77-79 = 2.25
        } else if (finalGrade >= 74) {
            finalGradeEquivalent = 2.00;  // 74-76 = 2.00
        } else if (finalGrade >= 71) {
            finalGradeEquivalent = 1.75;  // 71-73 = 1.75
        } else if (finalGrade >= 68) {
            finalGradeEquivalent = 1.50;  // 68-70 = 1.50
        } else if (finalGrade >= 64) {
            finalGradeEquivalent = 1.25;  // 64-67 = 1.25
        } else if (finalGrade >= 60) {
            finalGradeEquivalent = 1.00;  // 60-63 = 1.00
        } else {
            finalGradeEquivalent = 0.50;  // Below 60 = 0.50
        }

        // System.out.printf("Student's Name: %s%n", studentName);

        // display the calculated final grade and its equivalent
        System.out.printf("\nFinal Grade: %.2f%n", finalGrade);
        System.out.printf("Equivalent: %.2f%n", finalGradeEquivalent);
    }
}

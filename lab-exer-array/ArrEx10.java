import java.util.Scanner;

public class ArrEx10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentsCount = in.nextInt();
        System.out.print("Enter number of subjects per student: ");
        int subjectsCount = in.nextInt();

        double[][] grades = new double[studentsCount][subjectsCount];

        for (int i = 0; i < studentsCount; i++) {
            System.out.printf("\nEnter grades for Student %d:%n", (i + 1));

            for (int j = 0; j < subjectsCount; j++) {
                System.out.printf("Subject %d: ", (j + 1));
                grades[i][j] = in.nextDouble();
            }
        }

        for (int i = 0; i < studentsCount; i++) {
            double gradesCount = 0;

            for (int j = 0; j < subjectsCount; j++) {
                gradesCount += grades[i][j];
            }

            System.out.printf("General Weighted Average of Student %d: %.2f%n", (i + 1), (gradesCount / subjectsCount));
        }

        in.close();
    }
}

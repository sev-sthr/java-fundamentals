import java.util.Scanner;

public class ArrEx8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1d array for 10 quizzes
        double[] quizzes = new double[10];
        double sum = 0, quizzesLen = quizzes.length;

        // input quiz scores
        System.out.println("Enter 10 quiz scores:");
        for (int i = 0; i < quizzesLen; i++) {
            System.out.printf("Quiz %d: ", i + 1);
            quizzes[i] = in.nextDouble();
            sum += quizzes[i];
        }

        // display result
        System.out.println("\nThe average of the 10 quizzes is: " + (sum / quizzesLen));
        in.close();
    }
}

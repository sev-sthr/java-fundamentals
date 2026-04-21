import java.util.Scanner;

public class DivisionMistakeCaught {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int numerator, denominator, result;

        System.out.print("Enter numerator >> ");
        numerator = in.nextInt();
        System.out.print("Enter denominator >> ");
        denominator = in.nextInt();

        try {
            result = numerator / denominator;
            System.out.println(numerator +" / " + denominator +" = " + result);
        } catch (ArithmeticException mistake) {
            System.out.println("Arithmetic exception was thrown and caught");
        }

        in.close();
    }
}

import java.util.Scanner;

public class SquareRootSum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.printf("");
        int num1 = in.nextInt();
        System.out.printf("");
        int num2 = in.nextInt();
        in.close();

        double squareRoot = Math.sqrt(num1+num2);
        System.out.printf("%.0f\n", squareRoot);
    }
}

import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int numerator, denominator, result;

        System.out.print("Enter numerator >> ");
        numerator = in.nextInt();
        System.out.print("Enter denominator >> ");
        denominator = in.nextInt();

        result = numerator / denominator;
        System.out.println(numerator +" / " + denominator +" = " + result);

        in.close();
    }
}

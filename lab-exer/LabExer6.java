import java.util.Scanner;

public class LabExer6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double squareMeters, hectares;

        System.out.println("Convert square meters to hectares");
        System.out.print("Enter a number in square meters: ");
        squareMeters = in.nextDouble();
        in.close();

        hectares = squareMeters / 10000;

        System.out.println("\n" + squareMeters + " square meters is equivalent to " + hectares + " hectares");
    }
}

import java.util.Scanner;

public class LabExer2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double length, width, area;

        System.out.println("Calculate area of a rectangle");
        System.out.print("Enter length: ");
        length = in.nextDouble();
        System.out.print("Enter width: ");
        width = in.nextDouble();
        in.close();

        area = length * width;

        System.out.println("\nThe area of the rectangle is " + area);
    }
}

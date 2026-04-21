import java.util.Scanner;

public class RectangleArea {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        double length, width, area;

        System.out.println("Calculate the area of a rectangle !");
        System.out.printf("Enter length: ");
        length = in.nextDouble();
        System.out.printf("Enter width: ");
        width = in.nextDouble();
        in.close();

        area = length * width;

        System.out.printf("The area of the rectangle is " + area + " cm2%n");
    }
}

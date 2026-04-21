import java.util.Scanner;

public class LabExer5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final double PI = 3.14159;
        double radius, area;

        System.out.println("Calculate area of a circle");
        System.out.print("Enter the radius of the circle: ");
        radius = in.nextDouble();
        in.close();

        area = PI * (radius * radius);

        System.out.println("\nWith radius " + radius + ", the area of the circle is " + area);
    }
}

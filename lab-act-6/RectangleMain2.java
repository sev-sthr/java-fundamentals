import java.util.Scanner;
public class RectangleMain2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = in.nextDouble();

        System.out.print("Enter width: ");
        double width = in.nextDouble();

        Rectangle r1 = new Rectangle(length, width);

        System.out.println("\nRectangle Details:");
        r1.displayInfo();

        in.close();
    }
}

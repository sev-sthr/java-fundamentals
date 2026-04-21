import java.util.Scanner;
public class RectangleMain3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("How many rectangles? ");
        int n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nRectangle " + i + ":");

            System.out.print("Enter length: ");
            double length = in.nextDouble();

            System.out.print("Enter width: ");
            double width = in.nextDouble();

            Rectangle rect = new Rectangle(length, width);
            rect.displayInfo();
        }

        in.close();
    }
}

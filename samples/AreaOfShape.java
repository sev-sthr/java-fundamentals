import java.util.Scanner;

public class AreaOfShape {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double radius, length, width, side, area;

        System.out.println("Compute the Area of a Shape");
        System.out.println("Choices:");
        System.out.println("(1) Area of a Circle");
        System.out.println("(2) Area of a Rectangle");
        System.out.println("(3) Area of a Square");
        System.out.print("Your Choice: ");
        byte choice = in.nextByte();

        switch (choice) {
            case 1:
                System.out.println("\nArea of a Circle...");
                System.out.print("Enter Radius: ");
                radius = in.nextDouble();
                area = Math.PI * radius;
                System.out.printf("The area of the circle is %.2f%n", area);
                break;

            case 2:
                System.out.println("\nArea of a Rectangle...");
                System.out.print("Enter Length: ");
                length = in.nextDouble();
                System.out.print("Enter Width: ");
                width = in.nextDouble();
                area = length * width;
                System.out.printf("The area of the Rectangle is %.2f%n", area);
                break;

            case 3:
                System.out.println("\nArea of a Square...");
                System.out.print("Enter Side: ");
                side = in.nextDouble();
                area = side * 4;
                System.out.printf("The area of the Square is %.2f%n", area);
                break;

            default:
                System.out.println("Invalid Choice!");
        }
        in.close();
    }
}

import java.util.Scanner;

public class LabExerIf6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double side1, side2, side3, base, height;

        // first ask what the user want to compute
        System.out.println("Choices:");
        System.out.println("(1) Perimeter of Triangle");
        System.out.println("(2) Area of Triangle");
        System.out.print("Your Choice: ");
        int choice = in.nextInt();

        switch (choice) {
            case 1:
                System.out.println("\nPerimeter of Triangle...");
                System.out.print("Enter 1st Side: ");
                side1 = in.nextDouble();
                System.out.print("Enter 2nd Side: ");
                side2 = in.nextDouble();
                System.out.print("Enter 3rd Side: ");
                side3 = in.nextDouble();

                double perimeter = side1 + side2 + side3; // formula: P = a + b + c
                System.out.printf("\nPerimeter is: %.2f%n", perimeter);
                break;

            case 2:
                System.out.println("\nArea of Triangle...");
                System.out.print("Enter Base: ");
                base = in.nextDouble();
                System.out.print("Enter Height: ");
                height = in.nextDouble();

                double area = 0.5 * base * height; // formula: A = (1/2) * b * h
                System.out.printf("\nArea is: %.2f%n", area);
                break;

            default:
                // if outside the range of 1-2, tell the user its invalid
                System.out.print("Invalid Choice!");
        }
        in.close();
    }
}

import java.util.Scanner;

public class LabExer3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double inches, feet;

        System.out.println("Convert inches to feet");
        System.out.print("Enter a number in inches: ");
        inches = in.nextDouble();
        in.close();

        feet = inches / 12;

        System.out.println("\n" + inches + " inches is equivalent to " + feet + " feet");
    }
}

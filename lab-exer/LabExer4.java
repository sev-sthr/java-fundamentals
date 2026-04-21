import java.util.Scanner;

public class LabExer4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double kilowatts, watts;

        System.out.println("Convert kilowatts to watts");
        System.out.print("Enter a number in kilowatts: ");
        kilowatts = in.nextDouble();
        in.close();

        watts = kilowatts * 1000;

        System.out.println("\n" + kilowatts + " kilowatts is equivalent to " + watts + " watts");
    }
}

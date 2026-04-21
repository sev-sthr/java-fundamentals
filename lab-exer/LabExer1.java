import java.util.Scanner;

public class LabExer1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double num1, num2, num3, sum, avg ;

        System.out.println("Calculate the average of 3 numbers");
        System.out.println("Enter 3 numbers");
        System.out.print("a: ");
        num1 = in.nextDouble();
        System.out.print("b: ");
        num2 = in.nextDouble();
        System.out.print("c: ");
        num3 = in.nextDouble();
        in.close();

        sum = num1 + num2 + num3;
        avg = sum / 3;

        System.out.println("\nWith sum of " + sum + ", the average is " + avg);
    }
}

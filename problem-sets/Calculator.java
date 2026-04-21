import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        byte count = 1, operator = 0;
        double num1, num2;

        System.out.printf("""
        Welcome to my mini calculator :)
        Enter an operation (1-4)
         1. Addition
         2. Subtraction
         3. Multiplication
         4. Division
        >\s""");

        while (operator < 1 || operator > 4) {
            if (count > 1) {
            System.out.printf("""
            \nEnter a valid operation! Only digit 1-4 are allowed...
             1. Addition
             2. Subtraction
             3. Multiplication
             4. Division
            >\s""");
            }
            count += 1;
            operator = in.nextByte();
        }

        System.out.println("\nEnter 2 numbers for the operation selected");
        System.out.printf("a: ");
        num1 = in.nextDouble();
        System.out.printf("b: ");
        num2 = in.nextDouble();
        in.close();

        if (operator == 1) {
            System.out.printf("(%.0f + %.0f): %.0f\n", num1, num2, (num1+num2));
        } else if (operator == 2) {
            System.out.printf("(%.0f - %.0f): %.0f\n", num1, num2, (num1-num2));
        } else if (operator == 3) {
            System.out.printf("(%.0f x %.0f): %.0f\n", num1, num2, (num1*num2));
        } else {
            if (num2 == 0) {
                System.out.println("You cannot divide by zero !!");
            } else {
                 System.out.printf("(%.2f ÷ %.2f): %.2f\n", num1, num2, (num1/num2));
            }
        }
    }
}

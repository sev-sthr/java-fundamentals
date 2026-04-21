import java.util.Scanner;

public class LargerThan {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num1, num2;

        System.out.println("Give the first number:");
        num1 = in.nextInt();
        System.out.println("Give the second number:");
        num2 = in.nextInt();
        in.close();

        if (num1 > num2) {
            System.out.println("Greater number is: " + num1);
        } else if (num1 < num2) {
            System.out.println("Greater number is: " + num2);
        } else {
            System.out.println("The numbers are equal!");
        }
    }
}

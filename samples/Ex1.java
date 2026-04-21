import java.util.Scanner;

public class Ex1 {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        int num1, num2, sum;

        System.out.println("Enter 2 Numbers to add");
        System.out.printf("a: ");
        num1 = in.nextInt();
        System.out.printf("b: ");
        num2 = in.nextInt();

        sum = num1 + num2;

        System.out.printf(num1 + " + " + num2 + " is " + sum + "\n");
        in.close();
    }
}

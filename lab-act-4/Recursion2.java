import java.util.Scanner;

public class Recursion2 {
    public static int factorial(int k) {
        if (k > 0) {
            return k * factorial(k - 1);
        } else {
            return 1;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter int: ");
        int n = in.nextInt();

        if (n < 0) {
            System.out.println("You cant factorial a negative number mate");
            return;
        }

        int result = factorial(n);
        System.out.println("The factorial of " + n + " is " + result);
    }
}

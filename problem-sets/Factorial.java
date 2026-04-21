import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 0;
        int product = 1;

        do {
            System.out.print("Enter n: ");
            n = in.nextInt();
            if (n <= 0)
                System.out.println("Enter a valid n!");
        } while (n <= 0);

        for (int i = n; i > 0; i--) {
            product *= i;
        }

        System.out.printf("The factorial of %d is: %d%n", n, product);
        in.close();
    }
}

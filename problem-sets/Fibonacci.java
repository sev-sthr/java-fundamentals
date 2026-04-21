import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 0;
        int fibonacci = 1;

        do {
            System.out.print("Enter n: ");
            n = in.nextInt();
            if (n <= 0)
                System.out.println("Enter a valid n!");
        } while (n <= 0);

        for (int i = n; i > 0; i--) {
            fibonacci *= i;
        }

        System.out.printf("Fibonacci sequence (first %d terms): %d%n", n, fibonacci);
        in.close();
    }
}

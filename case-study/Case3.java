// CCPRGG1L Case Study
// Wesley F.
// COM252
// Case3

import java.util.Scanner;

public class Case3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long nFactorial = 1;

        System.out.println("Enter two non-negative integers:");
        int n = in.nextInt();
        int m = in.nextInt();

        // calculate the factorial of n
        for (int i = 1; i <= n; i++) {
            nFactorial *= i;
        }

        // check if m divides n!
        if (nFactorial % m == 0) {
            System.out.printf("%d divides %d!%n", m, n);
        } else {
            System.out.printf("%d does not divide %d!%n", m, n);
        }

        in.close();
    }
}

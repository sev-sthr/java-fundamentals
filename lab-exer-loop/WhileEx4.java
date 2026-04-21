import java.util.Scanner;

public class WhileEx4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 1, sum = 0;

        System.out.println("Enter numbers (0 to stop):");

        while (n != 0) {
            n = in.nextInt();
            // only add if not negative number
            if (n > 0) {
                sum += n;
            }
        }

        System.out.printf("Sum of positive numbers = %d%n", sum);
        in.close();
    }
}

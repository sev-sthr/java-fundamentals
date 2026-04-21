import java.util.Scanner;

public class ForEx2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n, sum = 0, num;

        System.out.print("Enter how many numbers: ");
        n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number " + i + ": ");
            num = in.nextInt();
            sum += num;
        }

        System.out.println("The sum is: " + sum);
        in.close();
    }
}

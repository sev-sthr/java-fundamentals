import java.util.Scanner;

public class Asterisk {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.printf("*");
        }

        in.close();
    }
}

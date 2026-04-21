import java.util.Scanner;

public class WhileEx3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = 0, sum = 0;

        System.out.println("Enter integers (end with 999):");

        while (num != 999) {
            sum += num;
            num = in.nextInt();
        }

        System.out.println("Sum = " + sum);
        in.close();
    }
}

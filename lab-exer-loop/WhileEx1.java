import java.util.Scanner;

public class WhileEx1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num, count = 1;

        System.out.print("Enter a number: ");
        num = in.nextInt();

        while (count <= num) {
            System.out.printf("%d, ", count);
            count++;
        }

        System.out.println("\nBuckle my shoe");
        in.close();
    }
}

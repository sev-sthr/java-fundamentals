import java.util.Scanner;

public class DoWhileTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int data;
        int sum = 0;

        do {
            System.out.print("Enter an int value (the program exits if the input is 0): ");
            data = in.nextInt();

            sum += data;
        } while (data != 0);

        System.out.println("The sum is " + sum);
        in.close();
    }
}

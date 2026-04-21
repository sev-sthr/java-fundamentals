import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        for (int i = 5; i > 0; i--) {
            System.out.println("Hello World!" + i);
        }

        Scanner in = new Scanner(System.in);
        String input = "";

        while (!input.equals("quit")) {
            System.out.print("Enter: ");
            input = in.nextLine().toLowerCase();
        }

        do {
            System.out.print("Input: ");
            input = in.nextLine().toLowerCase();
        } while (!input.equals("quit"));

        in.close();
    }
}

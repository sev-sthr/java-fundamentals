import java.util.Scanner;

public class CarryOn {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = "yes";

        while (!input.equals("no")) {
            System.out.printf("Shall we carry on? ");
            input = in.nextLine();
        }
        in.close();
    }
}

import java.util.Scanner;

public class CheckingTheAge {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num;

        System.out.printf("How old are you? ");
        num = in.nextInt();
        in.close();

        if (num > 0 && num < 120) {
            System.out.println("OK");
        } else {
            System.out.println("Impossible!");
        }
    }
}

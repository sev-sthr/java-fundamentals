import java.util.Scanner;

public class StrEx13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = in.nextLine();

        System.out.println("Substring (first 5 characters):  " + in.substring(0, 5));
        in.close();
    }
}

import java.util.Scanner;
import java.util.Pattern;
import java.util.Matcher;

public class Regex {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter n:");
        String input = in.nextLine();

        java.util.regex.Pattern pattern = "[a-z,A-Z]";
        Matcher match = pattern.matcher(input);

        in.close();
    }
}

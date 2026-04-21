import java.util.Scanner;

public class StrEx16 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String origStr = in.nextLine();
        String revStr = "";

        for (int i = origStr.length() - 1; i >= 0; i--) {
            revStr = revStr + origStr.charAt(i);
        }

        if (origStr.equalsIgnoreCase(revStr))
            System.out.println(origStr + " is a palindrome.");
        else
            System.out.println(origStr + " is not a palindrome.");

        in.close();
    }
}

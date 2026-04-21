import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str;
        boolean isPalindrome = true;

        System.out.print("Enter string: ");
        str = in.nextLine().toLowerCase().trim();

        if (isPalindrome) {
            for (int l = 0, r = str.length() - 1; l < r; l++, r--) {
                if (str.charAt(l) != str.charAt(r)) {
                    isPalindrome = false;
                    System.out.println("Not a palindrome");
                    System.exit(0);
                }
            }
        }

        System.out.println("A palindrome");
        in.close();
    }
}

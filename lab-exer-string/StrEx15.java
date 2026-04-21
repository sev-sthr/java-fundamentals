import java.util.Scanner;

public class StrEx15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String in = in.nextLine();

        String[] words = in.split(" ");
        System.out.println("The words are: ");

        for (String word : words) {
            System.out.println(word);
        }

        in.close();
    }
}

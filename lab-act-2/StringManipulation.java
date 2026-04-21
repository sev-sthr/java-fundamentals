import java.util.Scanner;

public class StringManipulation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str1, str2, str3;

        System.out.print("Input String 1: ");
        str1 = in.nextLine();
        System.out.print("Input String 2: ");
        str2 = in.nextLine();
        System.out.print("Input String 3: ");
        str3 = in.nextLine();

        System.out.println("\na. Length of String 1, String 2, String 3");
        System.out.println(str1.length());
        System.out.println(str2.length());
        System.out.println(str3.length());

        System.out.println("b. Replace spaces with asterisk * in String 1, 2, and 3");
        System.out.println(str1.replace(" ", "*"));
        System.out.println(str2.replace(" ", "*"));
        System.out.println(str3.replace(" ", "*"));

        System.out.println("c. Concatenate:");
        System.out.println(str1.concat("").concat(str2));
        System.out.println(str2.concat("").concat(str3));
        System.out.println(str1.concat("").concat(str2).concat(str3));

        System.out.println("d. Compare:");
        System.out.println(str1.compareTo(str2));
        System.out.println(str2.compareTo(str3));
        System.out.println(str2.compareTo(str1));
        System.out.println();

        in.close();
    }
}

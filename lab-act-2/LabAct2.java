import java.util.Scanner;

public class LabActivity2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String USERNAME = "WESLEY";
        String PASSWORD = "F.";
        int attempt = 0;
        int choice = 0;
        String str1, str2, str3;
        int numerator, denominator, result;

        while (attempt <= 3) {
            System.out.print("Enter Username: ");
            String InputUserName = in.nextLine().toUpperCase().trim();

            System.out.print("Enter Password: ");
            String InputPassword = in.nextLine().toUpperCase().trim();

            if (InputUserName.equals(USERNAME) && InputPassword.equals(PASSWORD)) {
                System.out.println("Login Successful.");
                break;
            }  else {
                System.out.println("Incorrect Password Or Username! Please Try Again...");
                attempt++;
            }

            if (attempt == 3) {
                System.out.println("Too Many Failed Attempts! Try Again Later.");
                return;
            }
        }

        System.out.println("\nLaboratory Activity #2");
        System.out.println("December 1, 2025");
        System.out.println("Programmed by: Wesley F.");

        while (true) {
            System.out.println("1. String Manipulation");
            System.out.println("2. Division");
            System.out.println("3. DivisionMistakeCaught");
            System.out.println("4. Exit");
            System.out.print("> ");
            choice = in.nextInt();
            in.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("\nInput String 1: ");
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
                    continue;

                } case 2 -> {
                    System.out.print("Enter numerator >> ");
                    numerator = in.nextInt();
                    System.out.print("Enter denominator >> ");
                    denominator = in.nextInt();

                    result = numerator / denominator;
                    System.out.println(numerator +" / " + denominator +" = " + result + "\n");
                    continue;

                } case 3 -> {
                    System.out.print("Enter numerator >> ");
                    numerator = in.nextInt();
                    System.out.print("Enter denominator >> ");
                    denominator = in.nextInt();

                    try {
                        result = numerator / denominator;
                        System.out.println(numerator +" / " + denominator +" = " + result);
                    } catch (ArithmeticException mistake) {
                        System.out.println("Arithmetic exception was thrown and caught\n");
                    }
                    continue;

                } case 4 -> {
                    System.out.println("Exiting...");
                    return;

                } default -> {
                    System.out.println("Enter a valid choice!");
                    continue;
                }
            }
        }
    }
}

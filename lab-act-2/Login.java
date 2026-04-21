import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String USERNAME = "WESLEY";
        String PASSWORD = "F.";
        int attempt = 0;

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
    }
}

import java.util.regex.Pattern;

public class EmailValidator {
    private static final String EMAIL_REGEX = "^[\\w.%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public static boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public static void main(String[] args) {
        String[] tests = {
            "user@students.uni.com",
            "it.support+help@my-domain.co.au",
            "user@uni.edu",
            "user@domain..m"
        };

        for (String email : tests) {
            System.out.printf("%-30s -> %s%n", email, isValidEmail(email));
        }
    }
}

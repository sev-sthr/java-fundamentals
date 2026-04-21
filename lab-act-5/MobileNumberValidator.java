import java.util.regex.*;

public class MobileNumberValidator {
    private static final String MOBILE_REGEX = "^(\\+\\d{1,3}[- ]?)?\\d{10}$";
    private static final Pattern MOBILE_PATTERN = Pattern.compile(MOBILE_REGEX);

    public static boolean isValidMobile(String mobile) {
        return MOBILE_PATTERN.matcher(mobile).matches();
    }

    public static void main(String[] args) {
        String[] tests = {
            "531208316",
            "10531208316",
            "+00 531208316",
            "12345",
            "95397abc10"
        };

        for (String m : tests) {
            System.out.printf("%-20s -> %s%n", m, isValidMobile(m));
        }
    }
}

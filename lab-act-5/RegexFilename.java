import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class RegexFilename {
    public static void main(String[] args) {
        String regex = "^[a-zA-Z0-9_-]+\\.(jpg|png|gif)$";
        String filename = "file123.jpg";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(filename);

        if (matcher.matches()) {
            System.out.println("Valid image filename");
        } else {
            System.out.println("Invalid filename");
        }
    }
}

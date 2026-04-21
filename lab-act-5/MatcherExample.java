import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatcherExample {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("geeks", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher("GeeksforGeeks.org");

        while (matcher.find()) {
            System.out.println( "Pattern found from " + matcher.start() + " to " + (matcher.end() - 1) );
        }
    }
}

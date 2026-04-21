public class StrEx10 {
    public static void main(String[] args) {
        String sentence = "I love Java programming";
        String[] words = sentence.split(" ");

        for (String word : words) {
            System.out.println(word);
        }
    }
}

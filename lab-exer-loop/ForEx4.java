public class ForEx4 {
    public static void main(String[] args) {

        // outer loop
        for (int i = 1; i <= 5; i++) {

            // inner loop
            for (int j = 1; j <= 5; j++) {
                System.out.print((i * j) + "\t");
            }

            // new line after each row
            System.out.println();
        }
    }
}

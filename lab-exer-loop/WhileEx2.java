import java.util.Scanner;

public class WhileEx2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int x = 0, y = 0;

        while (x != 10) {
            x += 2;
            y += x;
            System.out.printf("%d %d \n", x, y);
        }

        in.close();
    }
}

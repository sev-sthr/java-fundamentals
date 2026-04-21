import java.util.Scanner;

public class Ex2 {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        int yearDate, diff;
        int currentYear = 2025;

        System.out.printf("Hi! what's your birth year? ");
        yearDate = in.nextInt();

        diff = currentYear - yearDate;

        System.out.printf("Currently it's 2025, so you are " + diff + " years old :D\n");
        in.close();
    }
}

import java.util.Scanner;

public class LabExerIf5Loop {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n;
        int lowest = 100000;
        int highest = 0;

        System.out.println("Determine the highest and lowest among five numbers...");

        for (int i = 0; i < 5; i++) {
            System.out.print("Input Number > ");
            n = in.nextInt();

            highest = (n > highest) ? n : highest;
            lowest = (n < lowest) ? n : lowest;
        }

        System.out.printf("Highest is > %d", highest);
        System.out.printf("\nlowest is > %d\n", lowest);

        in.close();
    }
}

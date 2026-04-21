import java.util.Scanner;

public class GiftTax {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double giftValue, tax;

        System.out.println("Value of the gift?");
        giftValue = in.nextDouble();
        in.close();

        if (giftValue >= 5000 && giftValue <= 25_000) {
            tax = 100 + (giftValue - 5000) * 0.08;
            System.out.println("Tax: " + tax);
        } else if (giftValue <= 55_000) {
            tax = 1700 + (giftValue - 25_000) * 0.10;
            System.out.println("Tax: " + tax);
        } else if (giftValue <= 200_000) {
            tax = 4700 + (giftValue - 55_000) * 0.12;
            System.out.println("Tax: " + tax);
        } else if (giftValue <= 1_000_000) {
            tax = 22_100 + (giftValue - 200_000) * 0.15;
            System.out.println("Tax: " + tax);
        } else if (giftValue > 1_000_000) {
            tax = 142_100 + (giftValue - 1_000_000) * 0.17;
            System.out.println("Tax: " + tax);
        } else {
            System.out.println("No tax!");
        }
    }
}

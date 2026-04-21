import java.util.Scanner;

public class LabExerIf8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String shirtSize;
        double shirtPrice, totalPrice;

        // discount constants
        final double XLDISCOUNT = 100;
        final double LDISCOUNT = 50;

        // ask for input values
        System.out.println("Program that will compute the discount of the purchased Shirt...");
        System.out.print("Shirt's Size (XL, L, M, S): ");
        shirtSize = in.nextLine();
        System.out.print("Shirt's Price: ");
        shirtPrice = in.nextDouble();
        in.close();

        // decide how much discount will give based on the given conditions
        if (shirtSize.equals("XL") && shirtPrice >= 500) {
            totalPrice = shirtPrice - XLDISCOUNT;
            System.out.printf("Discount: %.2f%n", XLDISCOUNT);
        } else if (shirtSize.equals("L") && shirtPrice >= 400) {
            totalPrice = shirtPrice - LDISCOUNT;
            System.out.printf("\nDiscount: %.2f%n", LDISCOUNT);
        } else {
            totalPrice = shirtPrice; // if no conditions are met, default to its original price
        }

        // display results
        System.out.printf("Total Price: %.2f%n", totalPrice);
    }
}

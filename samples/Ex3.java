import java.util.Scanner;

public class Ex3 {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        final double VAT = 0.12; // constant

        // initialize variables
        String itemPurchased;
        int quantity;
        double pricePerItem, amountTendered, subtotal, vatAmount, totalAmountDue, change;

        // ask for input values
        System.out.printf("Enter item purchased: ");
        itemPurchased = in.nextLine();
        System.out.printf("Enter quantity: ");
        quantity = in.nextInt();
        System.out.printf("Enter price per item: ");
        pricePerItem = in.nextDouble();
        System.out.printf("Enter amount tendered: ");
        amountTendered = in.nextDouble();
        in.close();

        // process values to compute results
        subtotal = quantity * pricePerItem;
        vatAmount = subtotal * VAT;
        totalAmountDue = subtotal + vatAmount;
        change = amountTendered - totalAmountDue;

        // display the results
        System.out.println("\n--- Receipt ---");
        System.out.printf("Item: %s\n", itemPurchased);
        System.out.printf("Quantity: %d\n", quantity);
        System.out.printf("Price per item: %.2f\n", pricePerItem);
        System.out.printf("Subtotal: %.2f\n", subtotal);
        System.out.printf("VAT (12%%): %.2f\n", vatAmount);
        System.out.printf("Total Amount Due: %.2f\n", totalAmountDue);
        System.out.printf("Amount Tendered: %.2f\n", amountTendered);
        System.out.printf("Change: %.2f\n", change);
    }
}

import java.util.Scanner;

public class LabExer7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double unitPrice, quantity, amount;

        System.out.println("Calculate the amount of unit price and quantity");
        System.out.print("Enter the unit price: ");
        unitPrice = in.nextDouble();
        System.out.print("Enter the quantity: ");
        quantity = in.nextDouble();
        in.close();

        amount = unitPrice * quantity;

        System.out.println("The total amount is " + amount);
    }
}

import java.util.Scanner;

public class DoEx4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double payment, total = 0;

        System.out.println("Electricity Bill Payment Kiosk");
        System.out.println("Enter 0 when you are done.\n");

        do {
            System.out.print("Enter payment amount: ");
            payment = in.nextDouble();

            if (payment < 0) {
                System.out.println("Invalid payment. Please enter a positive amount.");
            } else {
                total += payment;
            }

        } while (payment != 0);

        System.out.println("\nTotal payment: " + total);
        if (total >= 1000) {
            System.out.println("Thank you! Your electricity bill is fully paid.");
        } else {
            System.out.println("You still have an outstanding balance. Please complete your payment.");
        }

        // System.out.println(total >= 1000 ?
        //     "Thank you! Your electricity bill is fully paid." :
        //     "You still have an outstanding balance. Please complete your payment.");

        in.close();
    }
}

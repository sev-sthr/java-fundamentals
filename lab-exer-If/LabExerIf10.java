import java.util.Scanner;

public class LabExerIf10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int dayOfCall, timeOfCall;
        double durationOfCall, totalBillOfCall  = 0;

        // ask for necessary values to determine price rate
        System.out.print("Enter day of call: ");
        dayOfCall = in.nextInt();
        System.out.print("Time of call: ");
        timeOfCall = in.nextInt();
        System.out.print("Duration of call: ");
        durationOfCall = in.nextDouble();
        in.close();

        // decide the price of the rate based on the following conditions:
        if (dayOfCall >= 1 && dayOfCall <= 5) { // weekdays: monday as 1 to friday as 5 and so on
            if (timeOfCall >= 0600 && timeOfCall <= 1800) { // represent time in 24 hours format: 6AM to 6PM
                totalBillOfCall = Math.ceil(durationOfCall) * 2.50;
            } else {
                totalBillOfCall = Math.ceil(durationOfCall) * 2.00; // default rate outside of 6AM to 6PM range
            }
        } else if (dayOfCall >= 6 && dayOfCall <= 7) { // weekends: saturday as 6 and sunday as 7
            totalBillOfCall = Math.ceil(durationOfCall) * 1.50;
        } else {
            System.out.println("Invalid Day of Call!");	// complain if user gave a value outside of the specified range
        }

        // display calculated results
        System.out.printf("Total Bill of call: %.2f%n", totalBillOfCall);
    }
}

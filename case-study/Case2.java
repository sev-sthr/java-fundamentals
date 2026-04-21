// CCPRGG1L Case Study
// Wesley F.
// COM252
// Case2

import java.util.Scanner;

public class Case2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long num1, num2, sum, carry = 0, carryCount = 0;

        System.out.println("Enter two unsigned integers (less than 10 digits):");
        num1 = in.nextLong();
        num2 = in.nextLong();

        // loop as long as there are still num on left in either number
        while (num1 > 0 || num2 > 0) {

            // get the rightmost digit first, (the "ones" place) of each num using (n % 10), then add the two num with the carry
            sum = (num1 % 10) + (num2 % 10) + carry;

            // if the sum is 10 or more, it means a carry is needed
            if (sum >= 10) {
                carry = 1;
                carryCount++;
            } else {
                carry = 0;
            }

            // remove the rightmost digit from each num to process the next digit
            num1 /= 10;
            num2 /= 10;
        }

        if (carryCount >= 1) {
            System.out.printf("%d %s%n", carryCount, (carryCount == 1) ? "carry operation." : "carry operations.");
        } else {
            System.out.println("No carry operation.");
        }

        in.close();
    }
}

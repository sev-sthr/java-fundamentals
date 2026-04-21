// CCPRGG1L Case Study
// Wesley F.
// COM252
// Case1

import java.util.Scanner;

public class Case1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter numbers representing the sequence:");
        int num = in.nextInt();

        // assume that the sequence is jolly until it goes through the validations and proves otherwise
        boolean isJolly = true;

        // we only need to check if the sequence is 2 or more since a sequence of 0 or 1 is always jolly
        if (num > 1) {
            int[] numSequence = new int[num];
            boolean[] diffList = new boolean[num-1];

            // loop to read each num in the sequence
            for (int i = 0; i < num; i++) {
                numSequence[i] = in.nextInt();
            }

            // loop through the sequence to calculate each absolute differences
            // only loop up to [num-1] to avoid "ArrayIndexOutOfBoundsException" on numSequence[i+1]
            for (int i = 0; i < num-1; i++) {

                int diff = Math.abs(numSequence[i] - numSequence[i+1]);

                // conditions to check if the sequence is "not jolly", if the difference is:
                // - outside of the range (1 to [n-1])
                // - a duplicate difference is found
                if (diff == 0 || diff >= num || diffList[diff-1]) {
                    isJolly = false;
                    // exit the loop immediately as soon as we know that it is "not jolly" to prevent unnecessary calculations
                    break;
                } else {
                    // else "check" the diff result on the array that act as a checklist for the differences
                    diffList[diff-1] = true;
                }
            }
        }
        // if it pass all the tests, it means the sequence is jolly

        System.out.println(isJolly ? "Jolly" : "Not Jolly");
        in.close();
    }
}

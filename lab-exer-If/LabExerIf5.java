import java.util.Scanner;

public class LabExerIf5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n1, n2, n3, n4, n5, lowest, highest;

        System.out.println("Determine the highest and lowest among five numbers...");

        // get the 5 number from user
        System.out.print("Input Number: ");
        n1 = in.nextInt();
        System.out.print("Input Number: ");
        n2 = in.nextInt();
        System.out.print("Input Number: ");
        n3 = in.nextInt();
        System.out.print("Input Number: ");
        n4 = in.nextInt();
        System.out.print("Input Number: ");
        n5 = in.nextInt();
        in.close();

        // initialize highest and lowest by applying this simple logic:
        if (n1 > n2) { // if n1 is indeed greater than n2, it means n2 is lowest and n1 is highest
            highest = n1;
            lowest = n2;
        } else { // if the first condition is not true, it means n2 is bigger than n1
            highest = n2;
            lowest = n1;
        }

        // now, we compare the n3 to our current highest and lowest number using ternary-operator
        // make n3 the highest if its indeed bigger than our current number, if its not do nothing
        highest = (n3 > highest) ? n3 : highest;
        // make n3 the lowest if its indeed smaller than our current number, if its not do nothing
        lowest = (n3 < lowest) ? n3 : lowest;

        // same logic applies to n4 and n5
        highest = (n4 > highest) ? n4 : highest;
        lowest = (n4 < lowest) ? n4 : lowest;

        highest = (n5 > highest) ? n5 : highest;
        lowest = (n5 < lowest) ? n5 : lowest;

        // display the computed results
        System.out.printf("\nHighest is: %d%n", highest);
        System.out.printf("lowest is: %d%n", lowest);
    }
}

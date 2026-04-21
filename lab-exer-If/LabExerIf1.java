import java.util.Scanner;

public class LabExerIf1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n1, n2, n3, n4, n5, smallest;

        System.out.println("Will determine the smallest among the five...");

        // get the 5 number from user
        System.out.print("Enter Number: ");
        n1 = in.nextInt();
        System.out.print("Enter Number: ");
        n2 = in.nextInt();
        System.out.print("Enter Number: ");
        n3 = in.nextInt();
        System.out.print("Enter Number: ");
        n4 = in.nextInt();
        System.out.print("Enter Number: ");
        n5 = in.nextInt();
        in.close();

        // find the smallest number using ternary-operator, tracking the current smallest value each comparison
        // first, compare the first two numbers
        smallest = (n1 < n2) ? n1 : n2;
        // then check if n3 is lesser that our current smallest number
        smallest = (n3 < smallest) ? n3 : smallest;
        // do the same with the remaining number
        smallest = (n4 < smallest) ? n4 : smallest;
        smallest = (n5 < smallest) ? n5 : smallest;

        // display the result
        System.out.printf("\nThe smallest is %d%n", smallest);
    }
}

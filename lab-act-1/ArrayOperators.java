import java.util.Scanner;

public class ArrayOperators {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int size = 10;
        int[] arr1 = new int[size];
        int[] arr2 = new int[size];

        System.out.printf("Enter %d numbers for Array 1:", size);
        for (int i = 0; i < size; i++) {
            arr1[i] = in.nextInt();
        }

        System.out.printf("Enter %d numbers for Array 2:", size);
        for (int i = 0; i < size; i++) {
            arr2[i] = in.nextInt();
        }

        System.out.println("\nNum1\tNum2\tSum\tDifference\tProduct\tQuotient\tModulo");

        for (int i = 0; i < size; i++) {
            int n1 = arr1[i];
            int n2 = arr2[i];

            int sum = n1 + n2;
            int difference = n1 - n2;
            int product = n1 * n2;
            int quotient = n1 / n2;
            int modulo = n1 % n2;

            System.out.printf("%d\t%d\t%d\t%d\t%d\t%s\t%s%n", n1, n2, sum, difference, product, quotient, modulo);
        }

        in.close();
    }
}

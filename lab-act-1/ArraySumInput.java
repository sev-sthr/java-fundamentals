import java.util.Scanner;

public class ArraySumInput {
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

        System.out.println();
        for (int i = 0; i < size; i++) {
            int sum = arr1[i] + arr2[i];
            System.out.println(sum);
        }

        in.close();
    }
}

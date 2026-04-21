import java.util.Scanner;

public class LabActivity1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int choice;
        System.out.println("Laboratory Activity #1");
        System.out.println("December 1, 2025");
        System.out.println("Programmed by: Wesley F.\n");

        while (true) {
            System.out.println("1. Asterisk");
            System.out.println("2. Triangle");
            System.out.println("3. Reverse");
            System.out.println("4. Combine");
            System.out.println("5. ArraySum(Given)");
            System.out.println("6. ArraySum(Input)");
            System.out.println("7. ArrayOperators(Input)");
            System.out.println("8. Exit");
            System.out.print("> ");
            choice = in.nextInt();
            in.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter a number: ");
                    int n = in.nextInt();

                    for (int i = 1; i <= n; i++) {
                        System.out.print("*");
                    }

                    System.out.println("\n");
                    continue;

                } case 2 -> {
                    System.out.print("Enter a number: ");
                    int rows = in.nextInt();

                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }

                    System.out.println();
                    continue;

                } case 3 -> {
                    System.out.print("Enter a number: ");
                    int rows = in.nextInt();

                    for (int i = rows; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }

                    System.out.println();
                    continue;

                } case 4 -> {
                    System.out.print("Enter a number: ");
                    int rows = in.nextInt();

                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }

                    for (int i = rows; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) {
                            System.out.printf("*");
                        }
                        System.out.println();
                    }

                    System.out.println();
                    continue;

                } case 5 -> {
                    int[] arr1 = new int[10];
                    int[] arr2 = new int[10];
                    int count = 1;

                    for(int i = 0; i < 10; i++) {
                        arr1[i] = count;
                        arr2[i] = count + 1;
                        count += 2;
                    }

                    for (int i = 0; i < 10; i++) {
                        int sum = arr1[i] + arr2[i];
                        System.out.println(sum);
                    }

                    System.out.println();
                    continue;

                } case 6 -> {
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

                    System.out.println();
                    continue;

                } case 7 -> {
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

                    System.out.println();
                    continue;

                } case 8 -> {
                    System.out.println("Exiting...");
                    return;

                } default -> {
                    System.out.println("Enter a valid choice!");
                    continue;
                }

            }
        }
    }


}

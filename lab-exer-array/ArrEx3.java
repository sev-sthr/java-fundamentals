import java.util.Scanner;

public class ArrEx3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n, sum = 0;

        System.out.print("Enter no. of elements you want in array: ");
        n = in.nextInt();
        int a[] = new int[n];

        System.out.println("Enter all the elements:");
        for(int i = 0; i < n; i++){
            a[i] = in.nextInt();
            sum += a[i];
        }

        System.out.println("Sum: " + sum);
        in.close();
    }
}

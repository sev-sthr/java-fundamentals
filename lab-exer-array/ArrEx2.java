import java.util.Scanner;

public class ArrEx2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int n = in.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter elements:");

        // for reading array
        for(int i = 0; i < n; i++){
            arr[i] = in.nextInt();
        }

        // for printing array
        for(int i: arr){
            System.out.println("Element: " + i);
        }

        in.close();
    }
}

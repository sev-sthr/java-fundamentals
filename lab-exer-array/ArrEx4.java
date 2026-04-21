import java.util.Arrays;
import java.util.Scanner;

public class ArrEx4 {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the length of the array:");
        int length = in.nextInt();

        int [] myArray = new int[length];

        System.out.println("Enter the elements of the array:");
        for(int i = 0; i < length; i++) {
            myArray[i] = in.nextInt();
        }

        System.out.println(Arrays.toString(myArray));
        in.close();
    }
}

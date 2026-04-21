public class ArrEx1 {
    public static void main(String[] args) {
        // declares an array of integers
        int[] anArray;

        // allocates memory for 3 integers
        anArray = new int[3];

        // initialize first element
        anArray[0] = 1;

        // initialize second element
        anArray[1] = 2;

        // and so forth
        anArray[2] = 3;

        System.out.println("Element at index 0: " + anArray[0]);
        System.out.println("Element at index 1: " + anArray[1]);
        System.out.println("Element at index 2: " + anArray[2]);
    }
}

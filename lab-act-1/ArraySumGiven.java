public class ArraySumGiven {
    public static void main(String[] args) {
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

    }
}

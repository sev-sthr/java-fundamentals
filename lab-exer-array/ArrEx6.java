public class ArrEx6 {
    public static void main(String[] args) {
        int[] arrayNums = {24, 6, 47, 35, 2, 14};
        double arrayTotal = 0, arrayLen = arrayNums.length;

        for (int i = 0; i < arrayLen; i++) {
            arrayTotal += arrayNums[i];
        }

        System.out.printf("Average: %.2f%n", (arrayTotal / arrayLen));
    }
}

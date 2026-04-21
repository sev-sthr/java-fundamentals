public class ArrEx7 {
    public static void main(String[] args) {
        int[] arrayNums = {24, 6, 47, 35, 2, 14};

        for (int i = 0; i < arrayNums.length; i++) {
            if (arrayNums[i] % 2 == 1)
                System.out.println("Odd number = " + arrayNums[i]);
        }
    }
}

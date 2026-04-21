public class ArrEx9 {
    public static void main(String[] args){
        double[][] cans = {{185, 201.25},
                           {92, 100.50},
                           {370, 412.75},
                           {485, 555.25},
                           {209, 195.00},
                           {128, 160.00},
                           {84, 105.00},
                           {151, 188.75},
                           {32, 40.00},
                           {563, 703.75}};


        for (int row = 0; row < cans.length; row++) {
            double ans = 0;

            for (int column = 0; column < 1; column++) {
                ans = cans[row][column] * 1.25;
                ans = ans - cans[row][column + 1];
            }

            System.out.printf("Machine %d is off by %.2f%n", row, ans);
        }
    }
}

public class IterationTable1 {
    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 3; i++) {
            sum = sum + i;
            System.out.println("i = " + i + ", sum = " + sum);
        }

        /*
         * Simulation:
         *
         * Iteration | i | sum before | Computation | sum after | Printed Output
         * ----------|---|------------|-------------|-----------|----------------
         * 1         | 1 | 0          | 0 + 1       | 1         | i = 1, sum = 1
         * 2         | 2 | 1          | 1 + 2       | 3         | i = 2, sum = 3
         * 3         | 3 | 3          | 3 + 3       | 6         | i = 3, sum = 6
         *
         * Final Output:
         * i = 1, sum = 1
         * i = 2, sum = 3
         * i = 3, sum = 6
         */
    }
}

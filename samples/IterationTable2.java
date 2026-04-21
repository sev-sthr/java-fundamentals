public class IterationTable2 {
    public static void main(String[] args) {
        int x = 1;
        int total = 0;

        while (x <= 4) {
            total = total + (x * 2);
            x++;
        }

        /*
         * Simulation:
         *
         * Iteration | x before | total before | Computation (x*2) | total after | x after
         * ----------|----------|--------------|-------------------|-------------|--------
         * 1         | 1        | 0            | 0 + (1 * 2) = 2   | 2           | 2
         * 2         | 2        | 2            | 2 + (2 * 2) = 6   | 6           | 3
         * 3         | 3        | 6            | 6 + (3 * 2) = 12  | 12          | 4
         * 4         | 4        | 12           | 12 + (4 * 2) = 20 | 20          | 5
         *
         * Loop ends when x = 5 (condition x <= 4 is false)
         * Final total = 20
         */
    }
}

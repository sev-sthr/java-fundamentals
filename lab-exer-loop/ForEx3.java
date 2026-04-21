import java.util.Scanner;

public class ForEx3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int total = 0;

        for (int i = 5; i >= 1; i--) {
            if (i % 2 == 1) {
                total += i;
            } else {
                total -= i;
            }
        }

        /*
         * Simulation:
         *
         * Initialize: total = 0
         *
         * Loop: for (int i = 5; i >= 1; i--)
         *
         * Iteration | i value | Condition (i >= 1) | i % 2 == 1 (odd?) | Action        | total (after action)
         * ----------|---------|--------------------|-------------------|---------------|---------------------
         * 1         | 5       | true               | true              | total += 5    | 0 + 5 = 5
         * 2         | 4       | true               | false             | total -= 4    | 5 - 4 = 1
         * 3         | 3       | true               | true              | total += 3    | 1 + 3 = 4
         * 4         | 2       | true               | false             | total -= 2    | 4 - 2 = 2
         * 5         | 1       | true               | true              | total += 1    | 2 + 1 = 3
         * End       | 0       | false              |                   | Loop terminates
         *
         * Final value of total: 3
         */

        System.out.println(total);
        in.close();
    }
}

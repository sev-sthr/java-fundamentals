public class DoEx3 {
    public static void main(String[] args) {
        double n = 1, sum = 0, avg = 0;

        do {
            sum += n;
            n++;
        } while (n <= 10);

        avg = sum / 10;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }
}

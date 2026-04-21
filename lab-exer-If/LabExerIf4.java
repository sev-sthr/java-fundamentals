import java.util.Scanner;

public class LabExerIf4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int yearOfService, salary;
        double bonus = 0;

        // ask for input values
        System.out.println("XYZ Company year-end bonus computer...");
        System.out.print("Year of Service: ");
        yearOfService = in.nextInt();
        System.out.print("Salary: ");
        salary = in.nextInt();
        in.close();

        // compute the salary bonus based on their years of service
        if (yearOfService == 1) {
            bonus = salary * 0.10;
        } else if (yearOfService >= 2 && yearOfService <= 5) {
            bonus = salary * 0.20;
        } else if (yearOfService >= 6 && yearOfService <= 10) {
            bonus = salary * 0.50;
        } else if (yearOfService >= 11) {
            bonus = salary * 0.75;
        }

        System.out.printf("Bonus: %.2f%n", bonus);

        // computed by simply adding the salary and computed bonus
        System.out.printf("Total Salary: %.2f%n", salary + bonus);
    }
}

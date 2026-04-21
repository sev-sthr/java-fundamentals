import java.util.Scanner;

public class LabExerIf3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double  hoursWorked, hoursRate, basicSalary, bonus;

        // ask for n of hours of work and hourly rate
        System.out.println("Computing the weekly basic salary and bonus...");
        System.out.print("Hours worked for the week: ");
        hoursWorked = in.nextDouble();
        System.out.print("Hourly rate: ");
        hoursRate = in.nextDouble();
        in.close();

        // compute the salary bonus based on their hours of work on the entire week
        if (hoursWorked > 45) {
            bonus = 500;
        } else if (hoursWorked > 40 && hoursWorked <= 45) {
            bonus = 250;
        } else if (hoursWorked > 35 && hoursWorked <= 40) {
            bonus = 150;
        } else {
            bonus = 0;
        }

        basicSalary = hoursWorked * hoursRate;

        System.out.printf("\nBasic Salary: %.2f%n", basicSalary);
        System.out.printf("Bonus: %.2f%n", bonus);

        // total salary computed by simply adding the salary & bonus
        System.out.printf("Total Salary: %.2f%n", basicSalary + bonus);
    }
}

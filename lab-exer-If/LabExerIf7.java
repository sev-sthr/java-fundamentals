import java.util.Scanner;

public class LabExerIf7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double temperature;

        // get temperature value
        System.out.println("Computing the Condition of the Temperature...");
        System.out.print("Enter Temperature: ");
        temperature = in.nextDouble();
        in.close();

        if (temperature < 20) { // if its less than 20, display cold
            System.out.println("\nIT'S COLD!");
        } else if (temperature > 30){ // if its more than 30, display hot
            System.out.println("\nIT'S HOT!");
        } else { // if it doesn't fall on those 3 condition, display this
            System.out.println("\nCOOL CLIMATE!");
        }
    }
}

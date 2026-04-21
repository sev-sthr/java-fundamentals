import java.util.Scanner;

public class MadLibs {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        String place, adjective, animal, noun, verb;

        System.out.println("Welcome to simple Mad Libs game !!");
        System.out.printf("Enter a place: ");
        place = in.nextLine();

        System.out.printf("Enter an adjective: ");
        adjective = in.nextLine();

        System.out.printf("Enter an animal: ");
        animal = in.nextLine();

        System.out.printf("Enter a noun: ");
        noun = in.nextLine();

        System.out.printf("Enter a verb: ");
        verb = in.nextLine();
        in.close();

        System.out.printf("\nToday I went to the " + place + ". I saw a " + adjective + " " + animal + " jumping over a " + noun + ". It made me " + verb + "!%n");
    }
}

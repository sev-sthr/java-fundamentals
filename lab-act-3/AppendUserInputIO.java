import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AppendUserInputIO {
    public static void main(String[] args) {
        String fileName = "COM254_WESLEY_F.txt";
        File file = new File(fileName);

        try (Scanner in = new Scanner(System.in)) {

            // ensure file exists (create if missing)
            try {
                if (!file.exists()) {
                    boolean created = file.createNewFile();
                    System.out.println(created
                        ? "File created: " + file.getAbsolutePath()
                        : "File already exists: " + file.getAbsolutePath());
                } else {
                    System.out.println("File already exists: " + file.getAbsolutePath());
                }
            } catch (IOException e) {
                System.err.println("Error creating file: " + e.getMessage());
                return;
            } catch (SecurityException se) {
                System.err.println("Permission denied when creating file: " + se.getMessage());
                return;
            }

            System.out.println("Enter text to append (type a single line 'END' to finish):");

            // use BufferedWriter with FileWriter in append mode
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
                while (true) {
                    String line = in.nextLine();
                    if (line.equals("END")) {
                        break;
                    }
                    writer.write(line);
                    writer.newLine(); // add newline after each input line
                }
                System.out.println("Your input has been appended to: " + file.getAbsolutePath());
            } catch (IOException e) {
                System.err.println("Error writing to file: " + e.getMessage());
            } catch (SecurityException se) {
                System.err.println("Permission denied when writing: " + se.getMessage());
            }
        }
    }

}

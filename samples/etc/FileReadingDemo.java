import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.FileTime;
import java.util.Scanner;

public class FileReadingDemo {
    static final long MONITOR_INTERVAL = 5000;
    static final long MAX_FILE_SIZE = 10 * 1024 * 1024;
    static final String ALLOWED_EXTENSIONS = ".*\\.(yaml|toml|conf)$";
    static final String BINARY_EXTENSIONS = ".*\\.(exe|bin|mp4|zip|pdf|jpg|png)$";
    static final String[] COMMON_PATHS = { "config.yaml", "config.toml", "config.conf", };

    public static void main(String[] args) {
        Path configPath = null;
        String userHome = System.getProperty("user.home");
        // String os = System.getProperty("os.name").toLowerCase();
        // String sysPath = os.contains("win") ? "C:\\ProgramData\\app\\config.conf" : "/etc/app/config.conf";

        for (String p : COMMON_PATHS) {
            Path path = Paths.get(p);
            if (Files.exists(path)) {
                configPath = path;
                break;
            }
        }

        if (configPath != null) {
            System.out.println("Located configuration: " + configPath.toAbsolutePath());
        }

        Scanner in = new Scanner(System.in);

        if (configPath == null) {
            System.out.print("No configuration is found! Do you have an existing config file? (yes/no): ");
            String response = in.nextLine().trim().toLowerCase();

            if (response.equals("yes")) {
                System.out.print("Enter file path: ");
                String input = in.nextLine().trim();
                String expand = input.startsWith("~") ? input.replaceFirst("^~", userHome).replace("\\", "/") : input;
                configPath = Paths.get(expand);
            } else {
                configPath = Paths.get("config.yaml");
                try {
                    if (!Files.exists(configPath)) {
                        Files.createFile(configPath);
                    }
                } catch (IOException e) {
                    System.err.println("Failed to create config file: " + e.getMessage());
                }
            }
        }

        if (loadConfig(configPath)) {
            try {
                FileTime lastSeen = Files.getLastModifiedTime(configPath);
                System.out.println("Monitoring config " + configPath.toAbsolutePath() + " for changes... (ctrl+c to exit)");

                while (true) {
                    Thread.sleep(MONITOR_INTERVAL);
                    if (Files.exists(configPath)) {
                        FileTime currentModified = Files.getLastModifiedTime(configPath);
                        if (currentModified.compareTo(lastSeen) > 0) {
                            System.out.println("\nUpdate detected. Reloading config...");
                            loadConfig(configPath);
                            lastSeen = currentModified;
                        }
                    }
                }
            } catch (IOException | InterruptedException e) {
                System.err.println("Monitoring error: " + e.getMessage());
            }
        }
        in.close();
    }

    private static boolean loadConfig(Path path) {
        try {
            if (!Files.exists(path)) {
                System.err.println("File not found at " + path.toAbsolutePath());
                return false;
            }

            String fileName = path.getFileName().toString().toLowerCase();

            if (fileName.matches(BINARY_EXTENSIONS)) {
                System.err.println("That looks like a binary file. I'm a config loader, not a hex editor. Please provide a plain-text configuration file.");
                return false;
            }

            if (!fileName.matches(ALLOWED_EXTENSIONS)) {
                System.err.println("Unsupported format! Please use text-based config (.yaml, .toml, .conf).");
                return false;
            }

            if (!Files.isReadable(path)) {
                String os = System.getProperty("os.name").toLowerCase();
                String hint = os.contains("win") ? "Check Properties > Security" : "Run 'chmod +r " + fileName + "'";
                System.err.println("Access Denied: Read permission required. " + hint);
                return false;
            }

            if (!Files.isWritable(path)) {
                System.out.println("This configuration is read-only. Updates cannot be saved to the file...");
            }

            long fileSize = Files.size(path);
            if (fileSize > MAX_FILE_SIZE) {
                System.out.println("Configuration file size is " + fileSize + " bytes. Please note that this could cause large memory consumption or slow loading of file...");
            }

            System.out.println("Configuration successfully loaded: " + fileName);
            return true;

        } catch (IOException e) {
            System.err.println("Error while reading file: " + e.getMessage());
            return false;
        }
    }
}

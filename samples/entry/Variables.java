public class Variables {
    public static void main (String[] args) {

        /*
         * PRIMITIVE TYPES (lowercase)
         */

        // integers
        byte age = 18; // 1 byte
        short score = 128; // 2 bytes
        int money = 2_300_000; // 4 bytes
        long population = 11_000_000; // 8 bytes

        // with float values (.)
        float progress = 20.90f; // 4 bytes
        double finalProgress = 5200.2908; // 8 bytes

        char grade = 'A'; // 2 bytes, should be '' and one letter
        boolean isPassed = true; // ofc only true or false


        /*
         * NON-PRIMITIVE TYPES / REFERENCE / CLASS (PascalCase)
         */

        String name = "Sev"; // 4 bytes should be "", immutable u cant change it
        int[] arr = new int[1]; // arrays
        Scanner in = new Scanner(System.in); // an object, needs import
        // and more...
    }
}

import java.awt.*;
import java.util.Arrays;
import java.util.Date;

public class Intro {
    public static void main (String[] args) {
        // dates
        Date now = new Date();
        System.out.println(now);

        // pointers
        Point point1 = new Point(1, 1);
        Point point2 = point1;
        point1.x = 2;
        System.out.println(point2);

        // string .methods manipulation
        String message = "\\ Hello \'World\'! \\";
        System.out.println(message.endsWith("!"));
        System.out.println(message.startsWith("M"));
        System.out.println(message.indexOf("o"));
        System.out.println(message.replace("!", "?"));
        System.out.println(message.length());
        System.out.println(message.toLowerCase());
        System.out.println(message.toUpperCase());
        System.out.println(message.trim());
        System.out.println(message); // see its immutable

        // array
        int[] arr = new int[5];
        arr[3] = 4;
        arr[0] = 2;
        System.out.println(Arrays.toString(arr));
        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println(arr2.length);
    }
}

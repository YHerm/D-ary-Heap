import java.util.Scanner;

public class Util {

    public static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Scans an int and returns it.
     */
    public static int scanInt() {
        int num = Util.SCANNER.nextInt();
        Util.SCANNER.nextLine(); // Clean the line for next scans
        return num;
    }

    /**
     * Prints a given message, then scans an int and returns it.
     */
    public static int scanIntWithMessage(String msg) {
        System.out.println(msg);
        return scanInt();
    }

}

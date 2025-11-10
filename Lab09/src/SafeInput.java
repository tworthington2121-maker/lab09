import java.util.Scanner;

public class SafeInput {
    public static int getRangedInt(Scanner scanner, String prompt, int low, int high) {
        int value = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= low && value <= high)
                    valid = true;
                else
                    System.out.println("Number not in range [" + low + " - " + high + "]");
            } else {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
            }
        }
        return value;
    }
}

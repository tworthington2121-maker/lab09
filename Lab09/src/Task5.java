import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        int userValue = SafeInput.getRangedInt(new Scanner(System.in), "Enter an integer between 1 and 100: ", 1, 100);
        System.out.println("You entered: " + userValue);
    }
}

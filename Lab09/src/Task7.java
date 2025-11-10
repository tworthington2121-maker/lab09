import java.util.Scanner;
import java.util.Random;

public class Task7 {
    public static void main(String[] args) {
        int[] dataPoints = new int[100];
        Random rand = new Random();
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        int userValue = SafeInput.getRangedInt(new Scanner(System.in), "Enter an integer between 1 and 100: ", 1, 100);

        boolean found = false;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue) {
                System.out.println("The value " + userValue + " was found at array index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("The value " + userValue + " was not found in the dataPoints array.");
        }
    }
}

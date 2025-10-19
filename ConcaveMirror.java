import java.util.Scanner;

public class ConcaveMirror {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Accept image distance v and object distance u from user
        System.out.print("Enter the object distance (u) in cm: ");
        double u = scanner.nextDouble();
        System.out.print("Enter the image distance (v) in cm: ");
        double v = scanner.nextDouble();

        // 2. Make sure u is negative for concave mirrors
        if (u > 0) {
            u = -u;
        }

        // 3. Compute focal length using mirror formula
        double denominator = (1.0 / v) + (1.0 / u);
        double f = 1.0 / denominator;

        // 4. Display focal length and acceptability
        System.out.printf("Focal length (f): %.2f cm%n", f);

        if (f >= 21.0 && f <= 25.0) {
            System.out.println("Mirror is ACCEPTABLE (focal length is within the range 21.0 cm to 25.0 cm).");
        } else {
            System.out.println("Mirror is NOT ACCEPTABLE (focal length is NOT within the range 21.0 cm to 25.0 cm).");
        }

        scanner.close();
    }
}
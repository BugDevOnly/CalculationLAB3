import java.util.Scanner;
import java.util.Locale;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("--- Quadratic Equation Solver (ax² + bx + c = 0) ---");

        System.out.print("Enter a (coefficient a cannot be 0): ");
        double aSmith = scanner.nextDouble();

        if (aSmith == 0) {
            System.out.println("Error: 'a' cannot be 0. This is not a quadratic equation.");
            scanner.close();
            return;
        }

        System.out.print("Enter b: ");
        double bSmith = scanner.nextDouble();

        System.out.print("Enter c: ");
        double cSmith = scanner.nextDouble();

        double deltaSmith = bSmith * bSmith - 4 * aSmith * cSmith;
        System.out.printf("Delta = %.2f%n", deltaSmith);

        int numberOfRoots;

        if (deltaSmith > 0) {
            numberOfRoots = 2;
        } else if (deltaSmith == 0) {
            numberOfRoots = 1;
        } else {
            numberOfRoots = 0;
        }

        switch (numberOfRoots) {
            case 2:
                double x1Smith = (-bSmith - Math.sqrt(deltaSmith)) / (2 * aSmith);
                double x2Smith = (-bSmith + Math.sqrt(deltaSmith)) / (2 * aSmith);
                System.out.printf("x1 = %.2f%n", x1Smith);
                System.out.printf("x2 = %.2f%n", x2Smith);
                break;
            case 1:
                double xSmith = -bSmith / (2 * aSmith);
                System.out.printf("x = %.2f%n", xSmith);
                break;
            case 0:
                System.out.println("No real roots (delta < 0)");
                break;
            default:
                System.out.println("Unexpected error");
        }

        System.out.println("--- End of program ---");
        scanner.close();
    }
}
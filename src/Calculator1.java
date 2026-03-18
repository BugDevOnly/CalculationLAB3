import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Simple Calculator ---");

        System.out.print("Enter first number: ");
        float firstNumberSmith = scanner.nextFloat();

        System.out.print("Enter second number: ");
        float secondNumberSmith = scanner.nextFloat();

        float sumSmith = firstNumberSmith + secondNumberSmith;
        float differenceSmith = firstNumberSmith - secondNumberSmith;
        float productSmith = firstNumberSmith * secondNumberSmith;
        float quotientSmith = firstNumberSmith / secondNumberSmith;

        System.out.printf("Sum: %.2f%n", sumSmith);
        System.out.printf("Difference: %.2f%n", differenceSmith);
        System.out.printf("Product: %.2f%n", productSmith);
        System.out.printf("Quotient: %.2f%n", quotientSmith);

        System.out.println("--- End of program ---");

        scanner.close();
    }
}

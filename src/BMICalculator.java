import java.util.Scanner;
import java.util.Locale;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("--- BMI Calculator ---");

        System.out.print("Enter your height in meters (e.g. 1.75): ");
        float heightSmith = scanner.nextFloat();

        System.out.print("Enter your weight in kilograms: ");
        float weightSmith = scanner.nextFloat();

        float bmiSmith = weightSmith / (heightSmith * heightSmith);
        System.out.printf("Your BMI is: %.2f%n", bmiSmith);

        System.out.print("Result: ");

        if (bmiSmith < 16.00) {
            System.out.println("starvation");
        } else if (bmiSmith >= 16.00 && bmiSmith < 17.00) {
            System.out.println("emaciation");
        } else if (bmiSmith >= 17.00 && bmiSmith < 18.50) {
            System.out.println("underweight");
        } else if (bmiSmith >= 18.50 && bmiSmith < 23.00) {
            System.out.println("normal, low range");
        } else if (bmiSmith >= 23.00 && bmiSmith < 25.00) {
            System.out.println("normal, high range");
        } else if (bmiSmith >= 25.00 && bmiSmith < 27.50) {
            System.out.println("overweight, low range");
        } else if (bmiSmith >= 27.50 && bmiSmith < 30.00) {
            System.out.println("overweight, high range");
        } else if (bmiSmith >= 30.00 && bmiSmith < 35.00) {
            System.out.println("1st degree obesity");
        } else if (bmiSmith >= 35.00 && bmiSmith < 40.00) {
            System.out.println("2nd degree obesity");
        } else {
            System.out.println("3rd degree obesity");
        }

        System.out.println("--- End of program ---");

        scanner.close();
    }
}

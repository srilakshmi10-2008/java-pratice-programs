import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Temperature Converter ---");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose an option: ");

        int choice = sc.nextInt();

        System.out.print("Enter temperature: ");
        double temperature = sc.nextDouble();

        double result;

        switch (choice) {
            case 1:
                result = (temperature * 9 / 5) + 32;
                System.out.printf("%.2f Celsius = %.2f Fahrenheit%n", temperature, result);
                break;

            case 2:
                result = (temperature - 32) * 5 / 9;
                System.out.printf("%.2f Fahrenheit = %.2f Celsius%n", temperature, result);
                break;

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }
}
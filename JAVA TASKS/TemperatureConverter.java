import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        System.out.println("Enter the unit of temperature (C for Celsius, F for Fahrenheit, K for Kelvin): ");
        char unit = sc.next().toUpperCase().charAt(0);

        if (unit == 'C') {
            double fahrenheit = (temp * 9/5) + 32;
            double kelvin = temp + 273.15;
            System.out.println("Fahrenheit: " + fahrenheit);
            System.out.println("Kelvin: " + kelvin);
        } else if (unit == 'F') {
            double celsius = (temp - 32) * 5/9;
            double kelvin = celsius + 273.15;
            System.out.println("Celsius: " + celsius);
            System.out.println("Kelvin: " + kelvin);
        } else if (unit == 'K') {
            double celsius = temp - 273.15;
            double fahrenheit = (celsius * 9/5) + 32;
            System.out.println("Celsius: " + celsius);
            System.out.println("Fahrenheit: " + fahrenheit);
        } else {
            System.out.println("Invalid unit entered.");
        }

        sc.close();
    }
}
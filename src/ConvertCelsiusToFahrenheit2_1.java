import java.util.Scanner;
public class ConvertCelsiusToFahrenheit2_1 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your temperature in celsius: ");
        double celsius = input.nextDouble();
        double Fahrenheit = (9.0 / 5) * celsius + 32;
        System.out.println("Your temperature of " + celsius + " degrees celsius is " + Fahrenheit + " degrees fahrenheit.");
    }
}

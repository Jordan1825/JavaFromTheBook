import java.util.Scanner;
public class PopulationProjection02_11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of years: ");
        int info = input.nextInt();

        int currentPopulation = 312_032_486;
        int secondsPerYear = 365 * 24 * 60 * 60;
        int birthPerYear = secondsPerYear / 7;
        int deathPerYear = secondsPerYear / 13;
        int newImmigrant = secondsPerYear / 45;
        int netChangePerYear = birthPerYear + newImmigrant - deathPerYear;

        int year1Population = currentPopulation + birthPerYear + newImmigrant - deathPerYear;
        System.out.println("The population after " + info + " years is " + (currentPopulation + (netChangePerYear * info)));
    }
}
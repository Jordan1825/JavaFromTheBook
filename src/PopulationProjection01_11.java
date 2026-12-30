import java.util.Scanner;

public class PopulationProjection01_11 {
        public static void main (String[] args){

            int currentPopulation = 312_032_486;
            int secondsPerYear = 365 * 24 * 60 * 60;
            int birthPerYear = secondsPerYear / 7;
            int deathPerYear = secondsPerYear / 13;
            int newImmigrant = secondsPerYear / 45;


            int year1Population = currentPopulation + birthPerYear + newImmigrant - deathPerYear;
            System.out.println("Year one population is " + year1Population);

            int year2Population = (birthPerYear + newImmigrant - deathPerYear) * 2;
            year2Population += currentPopulation;
            System.out.println("Year two population is " + year2Population);

            int year3Population = (birthPerYear + newImmigrant - deathPerYear) * 3;
            year3Population += currentPopulation;
            System.out.println("Year three population is " + year3Population);

            int year4Population = (birthPerYear + newImmigrant - deathPerYear) * 4;
            year4Population += currentPopulation;
            System.out.println("Year four population is " + year4Population);

            int year5Population = (birthPerYear + newImmigrant - deathPerYear) * 5;
            year5Population += currentPopulation;
            System.out.println("Year five population is " + year5Population);


        }
    }



import java.util.Scanner;
public class FindNumberOfYearsInMinutes {
    public static void main (String[] Strings){

        double minInYear = 60 * 24 * 365;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of minutes: ");

        double min = input.nextDouble();

        long years = (long) (min / minInYear);
        int days = (int) (min / 60 / 24) % 365;


        System.out.println((int)min + " minutes is approximately " + years + " years and " + days + " days.");
    }
}

import java.util.Scanner;
public class ScienceCalculatingEnergy02_10 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the amount of water in Kilograms: ");
        double kilograms = input.nextDouble();
        System.out.println("Enter the initial temperature: ");
        double temp1 = input.nextDouble();
        System.out.println("Enter the final temperature");
        double temp2 = input.nextDouble();

        double joules = kilograms * (temp1 - temp2) * 4184;
        System.out.println("The energy needed is " + Math.abs(joules) + " joules.");
    }
}

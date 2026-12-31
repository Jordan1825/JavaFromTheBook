import java.util.Scanner;
public class Physics_FindingRunawayLength02_12 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter speed v: ");
        double speed = input.nextDouble();
        System.out.println("Enter acceleration a: ");
        double acceleration = input.nextDouble();

        double length = Math.pow(speed, 2) / (2 * acceleration);
        System.out.println("The minimum speed for this airplane is " + length);
    }
}

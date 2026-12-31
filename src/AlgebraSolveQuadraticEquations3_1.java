import java.util.Scanner;
public class AlgebraSolveQuadraticEquations3_1 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a, b, c, for the quadratic equation: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        double discriminant = Math.pow(b, 2) - 4 * a * c;
        if (discriminant > 0){
        double r1 = (-b + Math.sqrt(discriminant)) / (2 * a);
        double r2 = (-b - Math.sqrt(discriminant)) / (2 * a);
        System.out.println("The roots are " + r1 + " and " + r2);

        } else if(discriminant == 0) {
            System.out.println("The equation has one root" + (-b - Math.sqrt(0)) / (2 * a));
        } else {
            System.out.println("The equation has not real roots.");
        }

    }
}

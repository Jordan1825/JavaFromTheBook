import java.util.Scanner;
public class ComputingVolumeOfCylinder02_02 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius and length of a cylinder: ");
        double radius = input.nextDouble();
        double length = input.nextDouble();
        double area = radius * radius * Math.PI;
        System.out.println("The area is " + area);
        double volume = area * length;
        System.out.printf("The volume of the cylinder is " + "%.4f", volume);

    }
}

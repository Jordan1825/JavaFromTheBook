import java.util.Scanner;
public class FinancialAppCompoundValue02_13 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter monthly savings amount");
        double deposit = input.nextDouble();
        double month1 = deposit * (1 + 0.00417);
        System.out.println("After the first month, the account value is " + month1);

        double month2 = (deposit + month1) * (1 + 0.00417);
        System.out.printf("After the second month, the account value is %.3f%n", month2);

        double month3 = (deposit + month2) * (1 + 0.00417);
        System.out.printf("After the third month, the account value is %.3f%n", month3);

        double month4 = (deposit + month3) * (1 + 0.00417);
        System.out.printf("After the fourth month, the account value is %.3f%n", month4);

        double month5 = (deposit + month4) * (1 + 0.00417);
        System.out.printf("After the fifth month, the account value is %.3f%n", month5);

        double month6 = (deposit + month5) * (1 + 0.00417);
        System.out.printf("After the sixth month, the account value is %.3f%n", month6);

    }
}

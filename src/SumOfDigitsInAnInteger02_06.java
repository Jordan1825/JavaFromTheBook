import java.util.Scanner;
public class SumOfDigitsInAnInteger02_06 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer between 0 and 1000: ");
        int sampleNum = input.nextInt();
        sampleNum = Math.abs(sampleNum);
        int n = sampleNum % 10;
        int x = sampleNum / 10; // x is only being used
        int y = x % 10;

        int a = sampleNum % 10;
        int b = sampleNum / 10;
        int c = b / 10;

        int intTotal = n + y + c;

        System.out.println("The sum of all digits in " + sampleNum + " is " + intTotal);
    }
}

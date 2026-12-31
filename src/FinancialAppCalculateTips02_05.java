import java.util.Scanner;
public class FinancialAppCalculateTips02_05 {
    public static void main (String[] args){
       Scanner subtotal = new Scanner(System.in);
       Scanner gratuityRate = new Scanner(System.in);
       System.out.print("Enter subtotal and gratuity rate: ");

       double Subtotal = subtotal.nextDouble();
       double rate = gratuityRate.nextDouble();
       rate = rate / 100;
       rate = Subtotal * rate;
       double total = Subtotal + rate;


       System.out.println("The gratuity is " + rate + " total is " + total);
        }
    }


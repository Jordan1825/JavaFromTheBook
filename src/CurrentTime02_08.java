import java.util.Scanner;
public class CurrentTime02_08 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the time zone offset to GMT: ");
        int time = input.nextInt();
        long totalMilliseconds = System.currentTimeMillis();
        long totalSeconds = totalMilliseconds / 1000;
        long currentSeconds = totalSeconds % 60;
        long totalMinutes = totalSeconds / 60;
        long currentMinute = totalMinutes % 60;
        long totalHours = totalMinutes / 60;
        long currentHour = totalHours % 24 + time;
        System.out.println("The current time is " + currentHour + ":" + currentMinute + ":" + currentSeconds + "GMT");
    }
}

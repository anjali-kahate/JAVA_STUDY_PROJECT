package Daily_Program.Day2;

import java.util.Scanner;

public class DayOfTheWeekUsingSwitch {
    public static void main(String[] args) {
        int day;
        Scanner sc=new Scanner(System.in);
        System.err.println("Enter num");
        day=sc.nextInt();
        switch (day) {
            case 1:
                System.err.println("Monday");
                break;
            case 2:
                System.err.println("Tuesday");
                break;
            case 3:
                System.err.println("Wednesday");
                break;
            case 4:
                System.err.println("Thursday");
                break;
            case 5:
                System.err.println("Friday");
                break;
            case 6:
                System.err.println("Saturday");
                break;
            case 7:
                System.err.println("Sunday");
                break;
            default:
                throw new AssertionError();
        }
        
    }
}

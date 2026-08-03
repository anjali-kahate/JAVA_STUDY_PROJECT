package Daily_Program.Day2;
import java.util.*;

public class CheckLepYear {
    public static void main(String[] args) { 
        int y=2024;
     Scanner sc=new Scanner(System.in);
        System.out.println("Enter Year");
        y=sc.nextInt();
        if(y%400==0){
            System.out.println("It is leap year");
        }else if(y%4==0){
            System.out.println("It is leap year");
        }else if(y%100==0){
            System.out.println("It is not leap year");
        }else{
            System.out.println("It is not leap year");
        }
        sc.close();
    }
    
}

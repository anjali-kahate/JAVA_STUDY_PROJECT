package Daily_Program.Day5;
import java.util.*;

public class Demo2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name=");
        String s=sc.nextLine();
        System.out.println("Convert to Upper Case = "+s.toUpperCase());
         System.out.println("Convert to Upper Case = "+s.toLowerCase());
         System.out.println("Total Character = "+s.length());
            System.out.println("First Character = "+s.charAt(0));
            System.out.println("Last Character = "+s.charAt(s.length()-1)); 
         }
    }

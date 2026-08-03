package Daily_Program.Day1;
import java.util.*;
public class EvenOddNum {
    public static void main(String args[]){
        int num;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number=");
        num=sc.nextInt();
           if(num%2==0){
             System.out.println("It is even number");
           }
           else{
            System.out.println("It is Odd number");
           }                                      
    }
    
}

package Daily_Program.Day2;

import java.util.Scanner;

public class CheckNumIsPositiveNegativeZero {
    public static void main(String[] args) {
        double num;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num=");
        num=sc.nextDouble();
        if(num>0){
            System.out.println("Positive num");
        }else if(num<0){
            System.out.println("Negative num");
        }else{
           System.out.println("Zero num");
        }
    }
}

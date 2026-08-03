package Daily_Program.Day3;

import java.util.Scanner;

public class LargestOfTwoNumUsingMethod {
    public static void main(String[] args) {
        ToCheck();
    }
    public  static void ToCheck(){
        int a,b,c;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 num= ");
        a=sc.nextInt();
        System.out.println("Enter 2 num =");
        b=sc.nextInt();
        System.err.println("Enter 3 num =");
        c=sc.nextInt();
        if(a>b && a>c){
            System.out.println("1 Value is Largest value");
        }
        else if(b>c){
            System.out.println("2 Value is Largest value");
        }else{
            System.out.println("3 Value is Largest value");
        }

    }
    
}

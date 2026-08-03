package Daily_Program.Day3;

import java.util.Scanner;

public class AddTwoNumWithMethod {
    public static void main(String[] args) {
        Add();
    }
     public static void Add(){
        int a,b,sum;
        Scanner sc=new Scanner(System.in);
      System.out.print("Enter first num =");
      a=sc.nextInt();
      System.out.print("Enter second num =");
      b=sc.nextInt();
      sum=a+b;
      System.out.print("Sum is = "+sum);
    }
    
}

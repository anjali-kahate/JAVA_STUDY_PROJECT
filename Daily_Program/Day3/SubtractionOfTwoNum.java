package Daily_Program.Day3;

import java.util.Scanner;

public class SubtractionOfTwoNum {
    public static void main(String[] args) {
        Sub();
    }
    public static void Sub(){
        int a,b,sub;
        Scanner sc=new Scanner(System.in);
      System.out.print("Enter first num =");
      a=sc.nextInt();
      System.out.print("Enter second num =");
      b=sc.nextInt();
      sub=a-b;
      System.out.print("Sum is = "+Math.abs(sub));
    }
    
}

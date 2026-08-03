package Daily_Program.Day3;

import java.util.Scanner;

public class FintSquareOfNumUsingMethod {
    public static void main(String[] args) {
        Square();
    }
    public static void Square()
   {
        int a,squ;
        Scanner sc=new Scanner(System.in);
      System.out.print("Enter num = ");
      a=sc.nextInt();
      squ=a*a;
      System.out.print("Square num = "+squ);
   }
    
}

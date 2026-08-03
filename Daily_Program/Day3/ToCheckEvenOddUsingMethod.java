package Daily_Program.Day3;

import java.util.Scanner;

public class ToCheckEvenOddUsingMethod {
    public static void main(String[] args) {
        check();
    }
    public static void check(){
      int n;
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter num");
      n=sc.nextInt();
      if(n%2==0){
        System.out.println("It is even num");
      }else{
        System.out.println("It is Odd num");
      }
    }
    
}

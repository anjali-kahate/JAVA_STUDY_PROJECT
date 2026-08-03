package Daily_Program.Day1;
import java.util.*;
public class FindAreaOfRectangle {
    public static void main(String arg[]){
        double w,h,a;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter width=");
        w=sc.nextDouble();
        System.out.print("Enter hight=");
        h=sc.nextDouble();
        a=(w*h)/2;
        System.out.print("Area of rightangle is"+a);
    }
    
}

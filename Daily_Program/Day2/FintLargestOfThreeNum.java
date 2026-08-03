package Daily_Program.Day2;

public class FintLargestOfThreeNum {
    public static void main(String[] args) {
        int a=5,b=8,c=2;
        if(a>=b && a>=c){
            System.out.println(a +" is largest num");
        }else if(b>=a && b>=c){
            System.out.println(b +" is largest num");
        }else{
            System.out.println(c +" is largest num");
        }
    }
    
}

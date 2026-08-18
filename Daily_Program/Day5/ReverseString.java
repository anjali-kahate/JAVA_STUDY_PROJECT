package Daily_Program.Day5;

public class ReverseString {
    public static void main(String[] args) {
        String text="Vedant";
        String reversed ="";
        for(int i=text.length()-1;i>=0;i--){
            reversed = reversed + text.charAt(i);
        }                         
        System.out.println("Reverse name is= "+reversed);
    }
    
}

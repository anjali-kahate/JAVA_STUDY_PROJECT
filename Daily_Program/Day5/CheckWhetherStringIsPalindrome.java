package Daily_Program.Day5;

public class CheckWhetherStringIsPalindrome {
    public static void main(String[] args) {
         String s="level";
         if(isPalindrom(s)){
            System.out.println(s+ " is a palindron");
         }else{
            System.out.println(s+ " is not a palindron");
         }
    }
    public static boolean isPalindrom(String s){
        s=s.toLowerCase();
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            rev=rev + s.charAt(i);
        }
        return s.equals(rev);
    }
}

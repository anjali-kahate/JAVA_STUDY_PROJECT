package Daily_Program.Day5;

public class CountUpperAndLowerLetter {
    public static void main(String[] args) {
        String n="I Am Anjali";
        int uppercase=0;
        int lowercase=0;
        for(int i=0;i<n.length();i++){
        
        if ( Character.isLowerCase(n.charAt(i))) {
            lowercase++;
        } else if ( Character.isUpperCase(n.charAt(i))) {
            uppercase++;
        }
        }
        System.out.println("Upper Letter = "+uppercase);
        System.out.println("Lower Letter = "+lowercase);
        demo(n);
    }
    public static void demo(String s){
        String result="";
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(Character.isUpperCase(ch)){
           result = result + Character.toLowerCase(ch);
        }else if(Character.isLowerCase(ch)){
           result = result + Character.toUpperCase(ch);
        }else{
            result = result + ch;
        }
      }
      System.out.println("Result = "+result);
    }
}

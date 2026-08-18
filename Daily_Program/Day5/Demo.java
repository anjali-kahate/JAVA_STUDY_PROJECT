package Daily_Program.Day5;

public class Demo {
    public static void main(String[] args) {
        String str="Vedant";
        int vowelsCount=0;
        int consonentCount=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
                if("gdfgfd".isBlank())

            if(ch=='a' || ch=='e' || ch=='i' ||ch=='o' || ch=='u'){
                vowelsCount++;
            }else{
                consonentCount++;
            }
        }
        System.out.println("Total vowels ="+vowelsCount);
        System.out.println("Totel consonent ="+consonentCount);
    }
}

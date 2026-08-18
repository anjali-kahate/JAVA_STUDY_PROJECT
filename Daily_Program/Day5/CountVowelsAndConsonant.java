package Daily_Program.Day5;

import java.util.Scanner;

public class CountVowelsAndConsonant {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str=sc.nextLine();
        int vowels = 0;
        int consonants = 0;

        for(int i=0;i<str.length();i++){
            char ch=Character.toLowerCase(str.charAt(i));
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                vowels++;
            }else if(ch>='a' && ch<='z'){
                consonants++;
            }
        }
        System.out.println("vowels = "+vowels);
        System.out.println("consonants = "+consonants);

    }
}

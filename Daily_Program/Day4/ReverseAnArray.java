package Daily_Program.Day4;

import java.util.Arrays;

public class ReverseAnArray {
    public static void main(String[] args) {
        int n[]={1,2,3,4,5,6,7,8,9};
        for(int i=0;i<n.length/2;i++){
            int t=n[i];
            n[i]=n[n.length-1-i];
            n[n.length-1-i]=t;
        }
        System.out.println(""+Arrays.toString(n));
    }
    
}

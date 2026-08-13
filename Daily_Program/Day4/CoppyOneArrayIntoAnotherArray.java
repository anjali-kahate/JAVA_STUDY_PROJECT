package Daily_Program.Day4;

import java.util.Arrays;

public class CoppyOneArrayIntoAnotherArray {
    public static void main(String[] args) {
        int a[]={10,20,30};
        int b[] = Arrays.copyOf(a, a.length);
        int c[]=a.clone();
        int d[]=new int[a.length];
       
        System.out.println("veriable b value"+java.util.Arrays.toString(b));
        System.out.println("veriable c value"+java.util.Arrays.toString(c));

    }
}

package Daily_Program.Day4;

public class FindSmallestElement {
    public static void main(String[] args) {
        int n[]={7,2,5,0,1,3};
        int small=n[0];
        for(int i=0;i<n.length;i++){
            if(n[i]<small)
            {
                small=n[i];
            }
        }
        System.out.println("Smallest  number is = "+small);
    }
}

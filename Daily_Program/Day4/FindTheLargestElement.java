package Daily_Program.Day4;

public class FindTheLargestElement {
    public static void main(String[] args) {
        int n[]={7,2,5,0,1,3};
        int max=n[0];
        for(int i=0;i<n.length;i++){
            if(n[i]>max)
            {
                max=n[i];
            }
        }
        System.out.println("Max number is = "+max);
    }
    
}

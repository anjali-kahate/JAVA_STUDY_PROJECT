package Daily_Program.Day4;

public class FindAverageOfArrayElement {
    public static void main(String[] args) {
        int a[]={10,2,3,4,1};
        int sum=0;
        for(int i=0;i<a.length;i++){ 
            sum=sum+a[i]; 
            
        }
        double avg=sum/a.length;
        System.out.println("Array average is = "+avg);
    }
} 

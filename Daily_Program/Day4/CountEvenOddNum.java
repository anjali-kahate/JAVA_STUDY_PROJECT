package Daily_Program.Day4;

public class CountEvenOddNum {
    public static void main(String[] args) {
        int n[]={1,2,3,4,5,6,7,8,9};
        int evenCount=0;
        int oddCount=0;
        for(int i=0;i<n.length;i++){
            if (n[i]%2==0) {
               evenCount++;
            }else if(n[i]%2!=0){
              oddCount++;
            }
        }
        System.out.println("Even num is = "+evenCount);
        System.out.println("Odd num is = "+oddCount);
    }
}

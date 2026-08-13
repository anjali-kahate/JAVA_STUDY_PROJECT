package Daily_Program.Day4;

public class PrintDublicateElementAnArray {
    public static void main(String args[]){
      int n[]={10,20,30,40,10,60,10,20};
      for(int i=0;i<n.length;i++){
        for(int j=i+1;j<n.length;j++){
           if(n[i]==n[j]){

            System.out.println("Duplicate val is = "+n[i]);
        }
        }
        
      }
    }
    
}

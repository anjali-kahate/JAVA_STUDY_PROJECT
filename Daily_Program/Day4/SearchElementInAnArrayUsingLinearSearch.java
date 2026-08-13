package Daily_Program.Day4;

public class SearchElementInAnArrayUsingLinearSearch {
    public static void main(String[] args) {
        int n[]={10,20,30,40,50};
        int targetVal=30;
        int resultIndex=linearSearch(n, targetVal);
        
        if(resultIndex !=-1){
            System.out.println("Element found at index: "+resultIndex);
        }else{
            System.out.println("Element not found at index array.");
        }

        }
    
    public static int linearSearch(int arr[], int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;

    }
    
}


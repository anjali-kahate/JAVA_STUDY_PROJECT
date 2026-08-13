package Daily_Program.Day4;

public class StudentRecord {
    public static void main(String[] args) {
        // 10 student record
        int marks[]={85,92,78,64,99,45,72,88,91,56};
        //print all student marks
        System.out.println("All student marks: ");
        for(int m : marks){
            System.out.println(m + "");
        }
        int higest = marks[0];
        int lowest = marks[0];
        int total =0;
        for (int m : marks) {
            if(m>higest){
                higest = m;
            } 
            if(m<lowest){
                lowest = m;
            }
            total += m;
        }
        double avg = (double)total/marks.length;
        System.out.println("higst marks:="+higest);
        System.out.println("lowest marks:= "+lowest);
        System.out.println("Average marks:= "+avg);
    }
}

import java.util.ArrayList;
import java.util.Scanner;
public class StudentAttendanceManagement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> RollNo =new ArrayList<>();
        System.out.println("Enter Number of Students");
        int S=sc.nextInt();
        System.out.println("Enter Student Roll No");
        for(int i=0;i<S;i++){
            int r=sc.nextInt();
            RollNo.add(r);
        }
        System.out.println("Enter new Roll No to Add:");
        int New=sc.nextInt();
        System.out.println("Enter Roll to Remove: ");
        int Del=sc.nextInt();
        System.out.println("Enter Roll No to Search:");
        int Search=sc.nextInt();

        RollNo.add(New);
        System.out.println("student Added:"+New);

        int index=RollNo.indexOf(Del);
        RollNo.remove(index);
        System.out.println("Student Removed:"+Del);

        if(RollNo.contains(Search)){
            System.out.println("Student "+Search+" is present");
        }
        else{
            System.out.println("Student "+Search+" is Absent");
        }
        System.out.println("Final Attendance:"+RollNo);
    }
    
}
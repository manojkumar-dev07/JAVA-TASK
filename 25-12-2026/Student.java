import java.util.Scanner;

public class Student{
    private int RollNo;
    private String StuName;
    private int Marks;
    
    Student(int RollNo,String StuName,int Marks){
        this.RollNo=RollNo;
        this.StuName=StuName;
        SetMarks(Marks);
        
    }
    public String CalculateGrade(){
        if(Marks<60){
            return "Fail";
        }
        else if(Marks>60 && Marks<75){
            return "C";
        }
        else if(Marks>74 && Marks<90){
            return "B";
        }
        else{
            return "A";
        }

    }
    public void SetMarks(int mark){
        Marks=mark;
    }
    public int GetMarks(){
        return Marks;
    }
    public void Display(){
        System.out.println("Roll Number:"+RollNo);
        System.out.println("Student Name:"+StuName);
        System.out.println("Marks:"+GetMarks());
        System.out.println("Grade: "+CalculateGrade());
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        sc.nextLine();
        String n=sc.nextLine();
        int m=sc.nextInt();
        Student stu1 =new Student(r, n, m);
        stu1.Display();

    }
}
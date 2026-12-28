
import java.util.Scanner;

public class Employee1 {
    int EmpId;
    String EmpName;
    int BasicSalary;
    int Bonus;
    int total;

    Employee1(int id,String name,int BS,int B){
        EmpId=id;
        EmpName=name;
        BasicSalary=BS;
        Bonus=B;

    }
    void TotalSalary()
    {
        total=BasicSalary+Bonus;
    }
    void Display(){
        System.out.println("Employee Id:"+EmpId);
        System.out.println("Employee Name:"+EmpName);
        System.out.println("Basic Salary:"+BasicSalary);
        System.out.println("Bonus:"+Bonus);
        System.out.println("Total Salary:"+total);;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       
        int EmpId=sc.nextInt();
         sc.nextLine();
        String EmpName=sc.nextLine();
        int BasicSalary=sc.nextInt();
        int Bonus=sc.nextInt();
        Employee1 emp1=new Employee1(EmpId, EmpName, BasicSalary, Bonus);
        emp1.TotalSalary();
        emp1.Display();
    }

}
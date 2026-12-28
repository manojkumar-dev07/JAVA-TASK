import java.util.Scanner;

public class Employee{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Three Subject Scores:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        int total=a+b+c;
        float avg=(float)total/3;
        System.out.println("Total:"+total);
        System.out.println("Average:"+avg);
        if(a<35 || b<35 || c<35 || avg<60){
            System.out.println("Grade:Fail");
        }
        else if(avg<70){
            System.out.println("Grade:D");

        }
        else if(avg<80){
            System.out.println("Grade:C");
        }
        else if(avg<90){
            System.out.println("Grade:B");
        }
        else{
            System.out.println("Grade:A");
        }
    }
}
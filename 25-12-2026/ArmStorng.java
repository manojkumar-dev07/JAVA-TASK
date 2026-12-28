
import java.util.Scanner;

public class Armstrong{

    static boolean isArmstrong(int number){
        int temp=number;
        int original=number;
        int digit=0;
        int count=0;
        int New=0;

        while(temp>0){
            count+=1;
            temp=temp/10;
            
        }
        while(number>0){
            digit=number%10;
            New+=Math.pow(digit, count);
            number=number/10;

        }
        if(New==original){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        boolean result=isArmstrong(n);
        if(result){
            System.out.println(n+" is an Armstrong number");
        }
        else{
            System.out.println(n+" is not an Armstrong number");
        }

        
    
}
}
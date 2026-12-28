import java.util.Scanner;
public class ATMCashWithDraw{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter current balance");
        int balance=sc.nextInt();
        System.out.println("Enter amount to withdraw:");
        int Withdraw=sc.nextInt();

        int remaining;

        if(Withdraw>0 && Withdraw%100==0){
             if(balance>=Withdraw){
                System.out.println("Withdraw Successful");
                remaining=balance-Withdraw;
                System.out.println("Remaining Balance:"+remaining);

             }
             else{
                System.out.println("Insufficient Balance");
             }
        }
    }
    
}
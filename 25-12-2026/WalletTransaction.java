import java.util.Scanner;

public class WalletTransactionAnalyzer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Number of transaction:");
        int transactions=sc.nextInt();
        int deposit=0;
        int withdraw=0;

        for(int i=0;i<transactions;i++){
            int value=sc.nextInt();
            if(value<0){
                withdraw+=-value;
            }
            else{
                deposit+=value;
            }

        }
        System.out.println("Total Deposits:"+deposit);
        System.out.println("Total Withdraws:"+withdraw);
        System.out.println("Net Amount"+(deposit+withdraw));

    }
    
}
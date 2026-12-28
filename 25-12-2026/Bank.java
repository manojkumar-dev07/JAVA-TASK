import java.util.Scanner;

public class BankAccount {
    private int AccNo;
    private String AccHolder;
    private double Balance;

    public BankAccount(int AccNo,String AccHolder,Double Balance) {
        this.AccNo=AccNo;
        this.AccHolder=AccHolder;
        this.Balance=Balance;

    }

    

    public void deposit(double amount){
        if(amount>0){
            Balance+=amount;
            System.out.println("Deposit Successful");
        }
        else{
             System.out.println("Deposit unSuccessful");

        }
    
        
    }
    

    public void Withdraw(double amount){
        if(amount>0 && amount<=Balance){
            Balance-=amount;
            System.out.println("Withdrawal Successful");
        }
        else{
            System.out.println("Insufficient Successful");
        }
    }
    public double getBalance(){
        return Balance;
    }
    
    public void DisplayDetails(double d,double w){
        System.out.println("Account Holder: "+AccHolder);
        deposit(d);
        Withdraw(w);
        System.out.println(getBalance());
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int Ano=sc.nextInt();
        sc.nextLine();

        String Aho=sc.nextLine();
        double ib=sc.nextDouble();
        double d=sc.nextDouble();
        double w=sc.nextDouble();

        BankAccount acc1=new BankAccount(Ano, Aho, ib);
        acc1.DisplayDetails(d, w);
        
    }
    

    
}
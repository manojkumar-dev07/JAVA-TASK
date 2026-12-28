import java.util.Scanner;
public class LoanPayment{
    
    static int CalculateTotal(int payment,int months){
        int total=0;
        if(months>0){
            total=payment;
            return total+CalculateTotal(payment, months-1);
            
        }
          return total;
    }
  

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Payment Per Month: ");
        int p=sc.nextInt();
        System.out.println("Enter Number of Months: ");
        int m=sc.nextInt();

        System.out.println("Total Payment: "+CalculateTotal(p,m));
    }
}
import java.util.Scanner;

public class SmartElectricityBilling {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter customer name: ");
        String name=sc.nextLine();
        System.out.println("Enter number of units: ");
        int units=sc.nextInt();
        int FixedCharge=50;
        int total=0;
        
        if(units<=100){
            total=(FixedCharge+(units*2));

        }
        else if(units<=200){
            total=(100*2+(units-100)*3)+FixedCharge;
        }
        else{
            total=((100*2)+(100*3)+(units-200)*5)+FixedCharge;
        }
        System.out.println("Customer Name: "+name);
        System.out.println("Units Consumed: "+units);
        System.out.println("Total Bill: "+total);



    }
}
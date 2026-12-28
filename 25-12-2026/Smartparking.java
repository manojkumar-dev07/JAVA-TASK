import java.util.Scanner;

public class SmartParkingFee {
    static int CalculateParkingFee(int hours){
        if(hours<=2){
            return 2*20;
        }
        else if(hours<=5){
            return (2*20+(hours-2)*15);
        }
        else{
            return (2*20+3*15+(hours-5)*10);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter parking time in hours:");
        int h=sc.nextInt();
        System.out.println("Parking fee:"+CalculateParkingFee(h));
    }
    
}
import java.util.Scanner;
public class FoodDelivery {

    static int CalculateDeliveryCharge(int distance){
        if(distance<=3){
            return distance*20;
        }
        else if(distance<=7){
            return (3*20+(distance-3)*15);
        }
        else{
            return (3*20+4*15+(distance-7)*10);
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter distance :");
        int d=sc.nextInt();
        System.out.println("Delivery Charge:"+CalculateDeliveryCharge(d));
    }
}
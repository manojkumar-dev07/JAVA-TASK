import java.util.Scanner;

public class WareHouseBox {
    static int CalculateBoxes(int n){
        int total=0;
        if(n>0){
            total=n;
            return total+CalculateBoxes(n-1);

        }
        return total;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Racks: ");
        int n=sc.nextInt();
        System.out.println("Total Boxes: "+CalculateBoxes(n));
    }
}  
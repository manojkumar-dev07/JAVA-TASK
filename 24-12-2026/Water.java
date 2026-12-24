import java.util.Scanner;
public class water{
static int calculation(int InitalWater,int days,int DailyUsage,int Min,int RefillAmount){
int water=InitalWater;
int refill=0;
for(int j=1;j<=days;j++){
if(water<=Min){
water+=RefillAmount;
refill+=1;
water-=DailyUsage;
}
else{
water-=DailyUsage;
}
}
System.out.println(water);
return refill;
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int i=sc.nextInt();
int n=sc.nextInt();
int d=sc.nextInt();
int m=sc.nextInt();
int r=sc.nextInt();
int w=calculation(i,n,d,m,r);
System.out.println(w);
}
}
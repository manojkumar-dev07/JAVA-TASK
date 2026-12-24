import java.util.Scanner;
public class Metro{
static double FareCalc(int age,int distance,int PHI){
double fare;

fare=distance*10;
if(age<12)
{
fare-=fare*50/100;

}
else if(age>=60){
fare-=fare*30/100;

}
if(PHI==1){
fare+=fare*10/100;
}
return fare;
}
public static void main(String[] args)
{
double total=0;
int c=0;
Scanner sc=new Scanner(System.in);
int N=sc.nextInt();

for(int i=0;i<N;i++){
int a=sc.nextInt();
int d=sc.nextInt();
int p=sc.nextInt();

c+=((a>=60 || a <12)?1:0);
total+=FareCalc(a,d,p);

}
System.out.println(total);
System.out.println(c);
}
}
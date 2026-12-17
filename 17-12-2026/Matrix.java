mport java.util.Scanner;

public class MatrixRotation{
public  static void main(String[] args){
Scanner sc=new Scanner(System.in);
int r=sc.nextInt();
int c=sc.nextInt();
int[][] A=new int[r][c];

int[][] R=new int[c][r];

for(int i=0;i<r;i++){
for(int j=0;j<c;j++){
System.out.println("Enter ("+i+","+j+")position element: ");
A[i][j]=sc.nextInt();
}
}

for(int i=0;i<r;i++){
for(int j=0;j<c;j++){
R[j][r-1-i]=A[i][j];
}
}

for(int i=0;i<r;i++){
for(int j=0;j<c;j++){
System.out.print(R[i][j]+" ");
}
System.out.println();
}
}}

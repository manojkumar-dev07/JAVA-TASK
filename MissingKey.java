import java.util.Scanner;
public class MissingKeys {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int[] key = new int[10];
System.out.println("Enter 10 numbers:");
for (int i = 0; i < 10; i++) {
key[i] = sc.nextInt();
}
int duplicate = 0;
int missing = 0;
for (int i = 0; i < key.length; i++) {
for (int j = i + 1; j < key.length; j++) {
if (key[i] == key[j]) {
duplicate = key[i];
}
}}
for (int i = 1; i <= 10; i++) {
int count = 0;
for (int j = 0; j < key.length; j++) {
if (i == key[j]) {
 count++;
}
}
if (count == 0) {
missing = i;
}}
System.out.println("Duplicate: " + duplicate);
System.out.println("Missing: " + missing);
sc.close();}
}
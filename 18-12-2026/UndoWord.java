import java.util.Scanner;
public class UndoWord {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a sentence: ");
String str = sc.nextLine();
int position = str.lastIndexOf(" ");
if (position == -1) {
str = "";
} else {
str = str.substring(0, position);
}
System.out.println("After removing last word:");
System.out.println(str);
sc.close();
}
}


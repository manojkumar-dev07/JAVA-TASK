import java.util.Scanner;

public class Anagram {
public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.print("Enter first sentence: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second sentence: ");
        String s2 = sc.nextLine();

        s1 = s1.toLowerCase().replace(" ", "");
        s2 = s2.toLowerCase().replace(" ", "");

        boolean result = true;

        if (s1.length() != s2.length()) {
            result = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {

                char ch = s1.charAt(i);

                int count1 = 0;
                int count2 = 0;

                for (int j = 0; j < s1.length(); j++) {
                    if (s1.charAt(j) == ch) {
                        count1++;
                    }

                    if (s2.charAt(j) == ch) {
                        count2++;
                    }
                }

                if (count1 != count2) {
                    result = false;
                    break;
                }
            }
        }

        if (result) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Both sentences are Not Anagrams");
        }

        sc.close();
    }
}
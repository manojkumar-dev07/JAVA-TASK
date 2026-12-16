import java.util.Scanner;

public class NumberAnalysis {

    static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;

        int sum = 0;
        int reverse = 0;
        int count = 0;

        
        while (temp > 0) {
            int digit = temp % 10;

            sum = sum + digit;
            reverse = reverse * 10 + digit;
            count++;

            temp = temp / 10;
        }

        boolean palindrome = (original == reverse);

     
        temp = original;
        int armstrongSum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            armstrongSum += (int) Math.pow(digit, count);
            temp = temp / 10;
        }

        boolean armstrong = (original == armstrongSum);

      
        boolean prime = true;

        if (original <= 1) {
            prime = false;
        } else {
            for (int i = 2; i <= original / i; i++) {
                if (original % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        
        long fact = factorial(sum);

        System.out.println("\n===== NUMBER ANALYSIS =====");

        System.out.println("Original Number: " + original);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);
        System.out.println("Palindrome: " +
                (palindrome ? "Yes" : "No"));
        System.out.println("Armstrong: " +
                (armstrong ? "Yes" : "No"));
        System.out.println("Prime: " +
                (prime ? "Yes" : "No"));
        System.out.println("Factorial of Digit Sum: " + fact);

        sc.close();
    }
}

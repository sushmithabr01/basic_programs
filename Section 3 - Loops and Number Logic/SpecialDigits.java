import java.util.Scanner;
public class SpecialDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());
        int prime = 0, even = 0, odd = 0;
        if (n == 0) even++;
        while (n > 0) {
            int digit = n % 10;
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) prime++;
            if (digit % 2 == 0) even++;
            else odd++;
            n /= 10;
        }
        System.out.println("Prime Digits: " + prime);
        System.out.println("Even Digits: " + even);
        System.out.println("Odd Digits: " + odd);
        sc.close();
    }
}

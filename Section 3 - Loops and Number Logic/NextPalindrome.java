import java.util.Scanner;
public class NextPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int num = n + 1;
        while (num > 0) {
            int temp = num, reverse = 0;
            while (temp > 0) {
                reverse = reverse * 10 + temp % 10;
                temp /= 10;
            }
            if (num == reverse) {
                System.out.println("Next Palindrome: " + num);
                break;
            }
            num++;
        }
        sc.close();
    }
}

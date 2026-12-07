import java.util.Scanner;
public class StrongRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();
        for (int n = start; n <= end; n++) {
            int temp = n, sum = 0;
            do {
                int digit = temp % 10, fact = 1;
                for (int i = 1; i <= digit; i++) fact *= i;
                sum += fact;
                temp /= 10;
            } while (temp > 0);
            if (sum == n) System.out.println(n);
        }
        sc.close();
    }
}

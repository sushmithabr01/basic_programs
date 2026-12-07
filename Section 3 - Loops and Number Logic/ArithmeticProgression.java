import java.util.Scanner;
public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first term: ");
        int first = sc.nextInt();
        System.out.print("Enter common difference: ");
        int difference = sc.nextInt();
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();
        int sum = 0;
        if (n <= 0) System.out.println("Invalid number of terms");
        else {
            for (int i = 0; i < n; i++) {
                int term = first + i * difference;
                System.out.print(term + " ");
                sum += term;
            }
            System.out.println("\\nSum: " + sum);
        }
        sc.close();
    }
}

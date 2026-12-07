import java.util.Scanner;
public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();
        int binary = 0, place = 1;
        if (n < 0) System.out.println("Invalid Number");
        else if (n == 0) System.out.println("Binary: 0");
        else {
            while (n > 0) {
                binary += (n % 2) * place;
                place *= 10;
                n /= 2;
            }
            System.out.println("Binary: " + binary);
        }
        sc.close();
    }
}

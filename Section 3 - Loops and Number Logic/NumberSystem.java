import java.util.Scanner;
public class NumberSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive decimal number: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid Number");
            sc.close();
            return;
        }
        int[] bases = {2, 8, 16};
        String[] names = {"Binary", "Octal", "Hexadecimal"};
        for (int k = 0; k < 3; k++) {
            int temp = n;
            String result = "";
            if (temp == 0) result = "0";
            while (temp > 0) {
                int rem = temp % bases[k];
                if (rem < 10) result = rem + result;
                else result = (char)('A' + rem - 10) + result;
                temp /= bases[k];
            }
            System.out.println(names[k] + ": " + result);
        }
        sc.close();
    }
}

import java.util.Scanner;
public class NumberToWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] ones = {"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
        String[] teens = {"Ten","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};
        String[] tens = {"","","Twenty","Thirty","Forty","Fifty","Sixty","Seventy","Eighty","Ninety"};
        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();
        if (n < 100 || n > 999) System.out.println("Invalid Number");
        else {
            int h = n / 100, r = n % 100;
            System.out.print(ones[h] + " Hundred ");
            if (r >= 10 && r <= 19) System.out.println(teens[r - 10]);
            else {
                System.out.print(tens[r / 10] + " ");
                if (r % 10 != 0) System.out.print(ones[r % 10]);
            }
        }
        sc.close();
    }
}

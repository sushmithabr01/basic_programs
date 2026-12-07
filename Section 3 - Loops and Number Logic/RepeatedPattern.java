import java.util.Scanner;
public class RepeatedPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.next();
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j <= i; j++) System.out.print(s.charAt(i));
            System.out.print(" ");
        }
        sc.close();
    }
}

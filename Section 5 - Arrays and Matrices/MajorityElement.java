import java.util.Scanner;
public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int candidate = 0, count = 0;
        for (int value : a) {
            if (count == 0) candidate = value;
            count += value == candidate ? 1 : -1;
        }
        count = 0;
        for (int value : a) if (value == candidate) count++;
        if (count > n / 2) System.out.println("Majority Element: " + candidate);
        else System.out.println("No Majority Element");
        sc.close();
    }
}

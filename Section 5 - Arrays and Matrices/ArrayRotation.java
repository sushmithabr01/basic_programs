import java.util.Scanner;
public class ArrayRotation {
    static void reverse(int[] a, int start, int end) {
        while (start < end) {
            int temp = a[start];
            a[start++] = a[end];
            a[end--] = temp;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            a[i] = sc.nextInt();
        }
        System.out.print("Enter rotation positions: ");
        int k = sc.nextInt();
        if (n > 0) {
            k = ((k % n) + n) % n;
            reverse(a, 0, k - 1);
            reverse(a, k, n - 1);
            reverse(a, 0, n - 1);
        }
        for (int value : a) System.out.print(value + " ");
        sc.close();
    }
}

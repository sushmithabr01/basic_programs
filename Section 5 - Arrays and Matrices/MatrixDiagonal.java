import java.util.Scanner;
public class MatrixDiagonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter matrix size: ");
        int n = sc.nextInt();
        int[][] a = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) a[i][j] = sc.nextInt();
        int primary = 0, secondary = 0;
        for (int i = 0; i < n; i++) {
            primary += a[i][i];
            secondary += a[i][n - 1 - i];
        }
        System.out.println("Primary Diagonal Sum: " + primary);
        System.out.println("Secondary Diagonal Sum: " + secondary);
        if (primary > secondary) System.out.println("Primary diagonal is larger");
        else if (secondary > primary) System.out.println("Secondary diagonal is larger");
        else System.out.println("Both diagonal sums are equal");
        sc.close();
    }
}

import java.util.Scanner;
public class MatrixTranspose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        if (rows != cols) {
            System.out.println("In-place transpose requires a square matrix.");
            sc.close();
            return;
        }
        int[][] a = new int[rows][cols];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) a[i][j] = sc.nextInt();
        for (int i = 0; i < rows; i++)
            for (int j = i + 1; j < cols; j++) {
                int temp = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = temp;
            }
        System.out.println("Transpose Matrix:");
        for (int[] row : a) {
            for (int value : row) System.out.print(value + " ");
            System.out.println();
        }
        sc.close();
    }
}

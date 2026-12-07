import java.util.Scanner;
public class PerformanceRating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter performance score (0-100): ");
        int score = sc.nextInt();
        if (score < 0 || score > 100) System.out.println("Invalid Score");
        else if (score >= 90) System.out.println("Excellent");
        else if (score >= 75) System.out.println("Good");
        else if (score >= 50) System.out.println("Average");
        else System.out.println("Needs Improvement");
        sc.close();
    }
}

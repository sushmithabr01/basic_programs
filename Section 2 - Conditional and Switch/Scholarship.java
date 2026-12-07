import java.util.Scanner;
public class Scholarship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();
        System.out.print("Enter family income: ");
        double income = sc.nextDouble();
        if (marks >= 80 && attendance >= 75 && income <= 250000)
            System.out.println("Eligible for Scholarship");
        else System.out.println("Not Eligible for Scholarship");
        sc.close();
    }
}

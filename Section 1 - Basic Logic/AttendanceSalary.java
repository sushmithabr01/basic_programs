import java.util.Scanner;
public class AttendanceSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter total working days: ");
        int workingDays = sc.nextInt();
        System.out.print("Enter attended days: ");
        int attendedDays = sc.nextInt();
        if (workingDays > 0 && attendedDays >= 0 && attendedDays <= workingDays) {
            double payableSalary = (salary / workingDays) * attendedDays;
            System.out.println("Payable Salary: " + payableSalary);
        } else {
            System.out.println("Invalid attendance details");
        }
        sc.close();
    }
}

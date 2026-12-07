import java.util.Scanner;
public class VehicleInsurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter vehicle type (car/bike): ");
        String type = sc.next();
        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();
        System.out.print("Enter engine capacity: ");
        int cc = sc.nextInt();
        double premium;
        if (type.equalsIgnoreCase("car")) premium = cc * 10;
        else if (type.equalsIgnoreCase("bike")) premium = cc * 2;
        else {
            System.out.println("Invalid vehicle type");
            sc.close();
            return;
        }
        if (age > 5) premium += premium * 0.20;
        if (age > 10) premium += premium * 0.10;
        System.out.println("Insurance Premium: " + premium);
        sc.close();
    }
}

import java.util.Scanner;
public class DeliveryCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter delivery distance: ");
        double distance = sc.nextDouble();
        System.out.print("Are you a member? (yes/no): ");
        String member = sc.next();
        double charge;
        if (amount >= 1000) charge = 0;
        else if (distance <= 5) charge = 30;
        else charge = 30 + (distance - 5) * 10;
        if (member.equalsIgnoreCase("yes")) charge *= 0.50;
        System.out.println("Delivery Charge: " + charge);
        System.out.println("Total Amount: " + (amount + charge));
        sc.close();
    }
}

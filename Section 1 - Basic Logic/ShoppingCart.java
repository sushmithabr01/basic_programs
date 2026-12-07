import java.util.Scanner;
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double subtotal = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter product " + i + " price: ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            subtotal += price * quantity;
        }
        double gst = subtotal * 0.18;
        double discount = subtotal > 3000 ? subtotal * 0.05 : 0;
        double finalBill = subtotal + gst - discount;
        System.out.println("Subtotal: " + subtotal);
        System.out.println("GST: " + gst);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);
        sc.close();
    }
}

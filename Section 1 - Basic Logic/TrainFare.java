import java.util.Scanner;
public class TrainFare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();
        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();
        System.out.print("Enter class (Sleeper/AC/General): ");
        String type = sc.next();
        double rate;
        switch (type.toLowerCase()) {
            case "general": rate = 0.50; break;
            case "sleeper": rate = 1.00; break;
            case "ac": rate = 2.00; break;
            default:
                System.out.println("Invalid class");
                sc.close();
                return;
        }
        double fare = distance * rate;
        if (age < 5) fare = 0;
        else if (age >= 60) fare *= 0.80;
        System.out.println("Ticket Fare: Rs. " + fare);
        sc.close();
    }
}

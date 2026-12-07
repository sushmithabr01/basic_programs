import java.util.Scanner;
public class CinemaBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter movie type (2D/3D): ");
        String movie = sc.next();
        System.out.print("Enter seat category (Silver/Gold/Platinum): ");
        String seat = sc.next();
        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();
        double price;
        switch (seat.toLowerCase()) {
            case "silver": price = 150; break;
            case "gold": price = 250; break;
            case "platinum": price = 350; break;
            default:
                System.out.println("Invalid seat category");
                sc.close();
                return;
        }
        if (movie.equalsIgnoreCase("3D")) price += 100;
        else if (!movie.equalsIgnoreCase("2D")) {
            System.out.println("Invalid movie type");
            sc.close();
            return;
        }
        if (tickets <= 0) System.out.println("Invalid ticket count");
        else System.out.println("Total Ticket Cost: " + price * tickets);
        sc.close();
    }
}

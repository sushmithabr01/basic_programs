import java.util.Scanner;
public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email address: ");
        String email = sc.nextLine();
        int at = email.indexOf('@'), dot = email.lastIndexOf('.');
        if (at > 0 && dot > at + 1 && dot < email.length() - 1
                && email.indexOf('@', at + 1) == -1 && !email.contains(" "))
            System.out.println("Valid Email Address");
        else System.out.println("Invalid Email Address");
        sc.close();
    }
}

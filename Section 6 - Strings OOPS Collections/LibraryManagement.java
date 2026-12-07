import java.util.Scanner;
class Book {
    private int bookId;
    private String bookName;
    private boolean issued;
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        issued = false;
    }
    void issueBook() {
        if (!issued) { issued = true; System.out.println("Book issued successfully"); }
        else System.out.println("Book is already issued");
    }
    void returnBook() {
        if (issued) { issued = false; System.out.println("Book returned successfully"); }
        else System.out.println("Book was not issued");
    }
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Issued: " + issued);
    }
}
public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();
        Book b = new Book(id, name);
        int choice;
        do {
            System.out.println("\\n1. Display Book\\n2. Issue Book\\n3. Return Book\\n4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1: b.displayBook(); break;
                case 2: b.issueBook(); break;
                case 3: b.returnBook(); break;
                case 4: System.out.println("Thank You"); break;
                default: System.out.println("Invalid Choice");
            }
        } while (choice != 4);
        sc.close();
    }
}

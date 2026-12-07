import java.util.*;
class Student {
    int id;
    String name;
    double marks;
    Student(int id, String name, double marks) {
        this.id = id; this.name = name; this.marks = marks;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}
public class StudentRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        HashMap<Integer, Student> map = new HashMap<>();
        int choice;
        do {
            System.out.println("\\n1. Add Student\\n2. Search Student\\n3. Update Student");
            System.out.println("4. Delete Student\\n5. Display Students\\n6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    if (map.containsKey(id)) { System.out.println("ID already exists"); break; }
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    Student s = new Student(id, name, marks);
                    list.add(s); map.put(id, s);
                    System.out.println("Student Added");
                    break;
                case 2:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    if (map.containsKey(id)) map.get(id).display();
                    else System.out.println("Student Not Found");
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    if (map.containsKey(id)) {
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        name = sc.nextLine();
                        System.out.print("Enter New Marks: ");
                        marks = sc.nextDouble();
                        Student st = map.get(id);
                        st.name = name; st.marks = marks;
                        System.out.println("Student Updated");
                    } else System.out.println("Student Not Found");
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    Student removed = map.remove(id);
                    if (removed != null) { list.remove(removed); System.out.println("Student Deleted"); }
                    else System.out.println("Student Not Found");
                    break;
                case 5:
                    for (Student student : list) {
                        student.display();
                        System.out.println("------------");
                    }
                    break;
                case 6: System.out.println("Thank You"); break;
                default: System.out.println("Invalid Choice");
            }
        } while (choice != 6);
        sc.close();
    }
}

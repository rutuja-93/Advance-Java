import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;

        do {
            System.out.println("\n--- Student Admission System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student by ID");
            System.out.println("4. Delete All Students");
            System.out.println("5. Search Student by ID");
            System.out.println("6. Search Student by Email");
            System.out.println("7. Show All Students");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // ← consume leftover newline

            switch (choice) {
                case 1:
                    Student s1 = new Student();
                    System.out.print("Enter name: "); s1.setName(sc.nextLine());
                    System.out.print("Enter roll: "); s1.setRoll(sc.nextLine());
                    System.out.print("Enter address: "); s1.setAddress(sc.nextLine());
                    System.out.print("Enter email: "); s1.setEmail(sc.nextLine());
                    System.out.print("Enter phone: "); s1.setPhone(sc.nextLine());
                    System.out.print("Enter photo path: "); s1.setPhoto(sc.nextLine());
                    dao.addStudent(s1);
                    break;

                case 2:
                    System.out.print("Enter student ID to update: ");
                    int uid = sc.nextInt(); sc.nextLine();
                    Student s2 = dao.getStudentById(uid);
                    if (s2 != null) {
                        System.out.print("Enter new name: "); s2.setName(sc.nextLine());
                        System.out.print("Enter new roll: "); s2.setRoll(sc.nextLine());
                        System.out.print("Enter new address: "); s2.setAddress(sc.nextLine());
                        System.out.print("Enter new email: "); s2.setEmail(sc.nextLine());
                        System.out.print("Enter new phone: "); s2.setPhone(sc.nextLine());
                        System.out.print("Enter new photo: "); s2.setPhoto(sc.nextLine());
                        dao.updateStudent(s2);
                    } else {
                        System.out.println("❌ Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter student ID to delete: ");
                    int did = sc.nextInt(); sc.nextLine();
                    dao.deleteStudentById(did);
                    break;

                case 4:
                    dao.deleteAllStudents();
                    break;

                case 5:
                    System.out.print("Enter student ID to search: ");
                    int sid = sc.nextInt(); sc.nextLine();
                    Student s3 = dao.getStudentById(sid);
                    System.out.println(s3 != null ? s3 : "❌ Student not found!");
                    break;

                case 6:
                    System.out.print("Enter student email to search: ");
                    String email = sc.nextLine();
                    Student s4 = dao.getStudentByEmail(email);
                    System.out.println(s4 != null ? s4 : "❌ Student not found!");
                    break;

                case 7:
                    List<Student> list = dao.getAllStudents();
                    if (list.isEmpty()) System.out.println("No students found!");
                    else list.forEach(System.out::println);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 8);

        sc.close();
    }
}

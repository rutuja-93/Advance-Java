import controller.StudentController;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Admission Menu ---");
            System.out.println("1. Create Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student by ID");
            System.out.println("4. Delete All Students");
            System.out.println("5. Get Student by ID");
            System.out.println("6. Get Student by Name");
            System.out.println("7. Get Student by Email");
            System.out.println("8. Get Student by Phone");
            System.out.println("9. Get All Students");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    Student s = new Student();
                    System.out.print("Name: "); s.setName(sc.nextLine());
                    System.out.print("Roll: "); s.setRoll(sc.nextLine());
                    System.out.print("Address: "); s.setAddress(sc.nextLine());
                    System.out.print("Email: "); s.setEmail(sc.nextLine());
                    System.out.print("Phone: "); s.setPhone(sc.nextLine());
                    System.out.print("Photo: "); s.setPhoto(sc.nextLine());
                    controller.createStudent(s);
                    System.out.println("✅ Student created successfully.");
                }
                case 2 -> {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt(); sc.nextLine();
                    Student s = new Student();
                    s.setId(id);
                    System.out.print("New Name: "); s.setName(sc.nextLine());
                    System.out.print("New Roll: "); s.setRoll(sc.nextLine());
                    System.out.print("New Address: "); s.setAddress(sc.nextLine());
                    System.out.print("New Email: "); s.setEmail(sc.nextLine());
                    System.out.print("New Phone: "); s.setPhone(sc.nextLine());
                    System.out.print("New Photo: "); s.setPhoto(sc.nextLine());
                    controller.updateStudent(s);
                    System.out.println("✅ Student updated successfully.");
                }
                case 3 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    controller.deleteStudentById(id);
                    System.out.println("🗑️ Student deleted.");
                }
                case 4 -> {
                    controller.deleteAllStudents();
                    System.out.println("🧹 All students deleted.");
                }
                case 5 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    Student s = controller.getStudentById(id);
                    System.out.println(s != null ? s : "❌ Student not found.");
                }
                case 6 -> {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    Student s = controller.getStudentByName(name);
                    System.out.println(s != null ? s : "❌ Student not found.");
                }
                case 7 -> {
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    Student s = controller.getStudentByEmail(email);
                    System.out.println(s != null ? s : "❌ Student not found.");
                }
                case 8 -> {
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    Student s = controller.getStudentByPhone(phone);
                    System.out.println(s != null ? s : "❌ Student not found.");
                }
                case 9 -> {
                    List<Student> students = controller.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("📭 No students found.");
                    } else {
                        students.forEach(System.out::println);
                    }
                }
                case 0 -> {
                    System.out.println("👋 Exiting...");
                    return;
                }
                default -> System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDao studentDao = new StudentDao();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Get Student by ID");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter full name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();
                    System.out.print("Enter phone number: ");
                    String phone = scanner.nextLine();

                    Student newStudent = new Student(name, email, address, phone);
                    studentDao.addStudent(newStudent);
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    int fetchId = scanner.nextInt();
                    scanner.nextLine();
                    Student fetchedStudent = studentDao.getStudentById(fetchId);
                    if (fetchedStudent != null) {
                        System.out.println("\n--- Student Details ---");
                        System.out.println("ID: " + fetchedStudent.getId());
                        System.out.println("Name: " + fetchedStudent.getFullName());
                        System.out.println("Email: " + fetchedStudent.getEmail());
                        System.out.println("Address: " + fetchedStudent.getAddress());
                        System.out.println("Phone: " + fetchedStudent.getPhoneNumber());
                        System.out.println("Created At: " + fetchedStudent.getCreatedAt());
                    } else {
                        System.out.println("Student not found with ID " + fetchId + ".");
                    }
                    break;

                case 3:
                    System.out.print("Enter student ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new full name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    System.out.print("Enter new address: ");
                    String newAddress = scanner.nextLine();
                    System.out.print("Enter new phone number: ");
                    String newPhone = scanner.nextLine();

                    Student updatedStudent = new Student(newName, newEmail, newAddress, newPhone);
                    studentDao.updateStudent(updateId, updatedStudent);
                    break;

                case 4:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    studentDao.deleteStudent(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}

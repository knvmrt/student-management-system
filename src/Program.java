
import models.Student;
import services.StudentService;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();

        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("First Colloquium: ");
                    int firstColloquium = Integer.parseInt(scanner.nextLine());

                    System.out.print("Second Colloquium: ");
                    int secondColloquium = Integer.parseInt(scanner.nextLine());

                    System.out.print("Freelance Work: ");
                    int freelanceWork = Integer.parseInt(scanner.nextLine());

                    System.out.print("Attendance Score: ");
                    int attendanceScore = Integer.parseInt(scanner.nextLine());

                    Student student = new Student(
                            id, firstName, lastName, firstColloquium, secondColloquium, freelanceWork, attendanceScore
                    );

                    service.addStudent(student);
                    break;

                case 2:
                    service.listStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = Integer.parseInt(scanner.nextLine());

                    Student found = service.findStudentById(searchId);

                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("ID: ");
                    int updateId = Integer.parseInt(scanner.nextLine());

                    System.out.print("New First Name: ");
                    String newFirstName = scanner.nextLine();

                    System.out.print("New Last Name: ");
                    String newLastName = scanner.nextLine();

                    System.out.print("New First Colloquium: ");
                    int newFirstColloquium = Integer.parseInt(scanner.nextLine());

                    System.out.print("New Second Colloquium: ");
                    int newSecondColloquium = Integer.parseInt(scanner.nextLine());

                    System.out.print("New Freelance Work: ");
                    int newFreelanceWork = Integer.parseInt(scanner.nextLine());

                    System.out.print("New Attendance Score: ");
                    int newAttendanceScore = Integer.parseInt(scanner.nextLine());

                    service.updateStudent(
                            updateId,
                            newFirstName,
                            newLastName,
                            newFirstColloquium,
                            newSecondColloquium,
                            newFreelanceWork,
                            newAttendanceScore
                    );
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int deleteId = Integer.parseInt(scanner.nextLine());

                    service.deleteStudent(deleteId);
                    break;

                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}

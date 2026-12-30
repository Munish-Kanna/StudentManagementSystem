import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();
        manager.loadStudentsFromFile();

        while (true) {

            System.out.println("===== MK PROJECT 01 - STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View Students");
            System.out.println("5. Search Students");
            System.out.println("6. Exit");
            System.out.println("Need Input From Your Side - Enter your choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // Add Student
                    System.out.println("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.println("Enter Student Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Student Course: ");
                    String course = sc.nextLine();

                    Student student = new Student(id, name, age, course);

                    manager.addStudent(student);

                    break;

                case 2:
                    // Update Student
                    System.out.println("Enter Student ID to Update:");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter New Student Name:");
                    String newName = sc.nextLine();

                    System.out.println("Enter New Student Age:");
                    int newAge = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter New Student Course:");
                    String newCourse = sc.nextLine();

                    manager.updateStudent(updateId, newName, newAge, newCourse);
                    break;

                case 3:
                    // Delete Student
                    System.out.println("Enter Student ID to Delete:");
                    int deleteId = sc.nextInt();

                    manager.deleteStudent(deleteId);
                    break;

                case 4:
                    // View Students
                    manager.viewStudents();
                    break;

                case 5:
                    // Search Students
                    System.out.println("Enter Student ID to Search");
                    int searchId = sc.nextInt();

                    manager.searchStudent(searchId);
                    break;

                case 6:
                    // Exit
                    System.out.println("Thank you for using MK Project 01!");
                    sc.close();
                    return;

                default:
                    // Invalid choice
                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");
                    break;
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
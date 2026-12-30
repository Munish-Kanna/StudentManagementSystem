import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StudentManager {

    public void saveStudentsToFile() {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (int i = 0; i < studentList.size(); i++) {
                writer.write(studentList.get(i).toFileFormat() + "\n");
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error while saving student details!");
        }
    }

    public void loadStudentsFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("students.txt"));

            String line;

            while ((line = reader.readLine()) != null) {
                Student student = Student.fromFileFormat(line);
                studentList.add(student);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous student records found!");
        }
    }

    // ArrayList - Inga multiple objects store pannalam
    // <Student> - Endha type of objects store pannanum nu specify pandrom
    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) {

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == student.getId()) {
                System.out.println("Student ID Already exists!");
                return;
            }
        }

        studentList.add(student);
        saveStudentsToFile();
        System.out.println("Student added successfully!");
    }

    public void updateStudent(int id, String newName, int newAge, String newCourse) {

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                System.out.println("Student found!");
                studentList.get(i).setName(newName);
                studentList.get(i).setAge(newAge);
                studentList.get(i).setCourse(newCourse);
                saveStudentsToFile();
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void deleteStudent(int id) {

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                System.out.println("Student found!");
                studentList.remove(i);
                saveStudentsToFile();
                System.out.println("Student deleted sucessfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void viewStudents() {

        if (studentList.isEmpty()) {
            System.out.println("No students found!");
        } else {
            for (int i = 0; i < studentList.size(); i++) {
                System.out.println(studentList.get(i));
            }
        }
    }

    public void searchStudent(int id) {

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                System.out.println("Student found!");
                System.out.println(studentList.get(i));
                return;
            }
        }

        System.out.println("Student not found!");
    }

}
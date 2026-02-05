import java.util.HashMap;
import java.util.Map;

public class StudentMain {

    public static void main(String[] args) {

        Map<Integer, String> students = new HashMap<>();

        try {
            StudentManager.addStudent(students, 1, "Alice");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }


        try {
            StudentManager.addStudent(students, -2, "Bob");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }


        try {
            StudentManager.addStudent(students, 2, "");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }


        try {
            StudentManager.addStudent(students, 3, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }


        StudentManager.searchStudent(students, 1);
        StudentManager.searchStudent(students, 10);


        StudentManager.removeStudent(students, 1);
        StudentManager.removeStudent(students, 5);


        StudentManager.addStudent(students, 4, "Chris");
        StudentManager.addStudent(students, 6, "Diana");


        StudentManager.findStudentWithHighestId(students);
        StudentManager.findStudentWithLowestId(students);


        System.out.println("Sorted Students:");
        StudentManager.sortStudents(students)
                .forEach((id, name) ->
                        System.out.println("ID = " + id + ", Name = " + name));
    }
}

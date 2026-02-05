import java.util.Map;
import java.util.TreeMap;

public class StudentManager {

    public static void addStudent(Map<Integer, String> students, int studentId, String name) {

        if (students == null) {
            throw new NullPointerException("Student map cannot be null!");
        }

        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID cannot be zero or negative!");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be null or empty!");
        }

        students.put(studentId, name);
        System.out.println("Student added: ID = " + studentId + ", Name = " + name);
    }

    public static Map<Integer, String> sortStudents(Map<Integer, String> students) {
        if (students == null) {
            throw new NullPointerException("Student map cannot be null!");
        }
        return new TreeMap<>(students);
    }

    public static void searchStudent(Map<Integer, String> students, int studentId) {
        if (students.containsKey(studentId)) {
            System.out.println("Student found: ID = " + studentId +
                    ", Name = " + students.get(studentId));
        } else {
            System.out.println("Student with ID " + studentId + " not found!");
        }
    }

    public static void removeStudent(Map<Integer, String> students, int studentId) {
        if (students.remove(studentId) != null) {
            System.out.println("Student removed with ID = " + studentId);
        } else {
            System.out.println("No student found with ID = " + studentId);
        }
    }

    public static void findStudentWithHighestId(Map<Integer, String> students) {
        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        int maxId = students.keySet().stream().max(Integer::compare).get();
        System.out.println("Highest ID Student: ID = " + maxId +
                ", Name = " + students.get(maxId));
    }

    public static void findStudentWithLowestId(Map<Integer, String> students) {
        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        int minId = students.keySet().stream().min(Integer::compare).get();
        System.out.println("Lowest ID Student: ID = " + minId +
                ", Name = " + students.get(minId));
    }
}

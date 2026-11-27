
import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private final ArrayList<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {
        if (findStudent(student.getStudentId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    public Student findStudent(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }
        return null;
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public boolean updateStudent(String oldId, Student updatedStudent) {
        Student existing = findStudent(oldId);

        if (existing == null) {
            return false;
        }

        Student duplicate = findStudent(updatedStudent.getStudentId());

        if (duplicate != null && duplicate != existing) {
            return false;
        }

        int index = students.indexOf(existing);
        students.set(index, updatedStudent);
        return true;
    }

    public boolean deleteStudent(String studentId) {
        Student student = findStudent(studentId);

        if (student == null) {
            return false;
        }

        students.remove(student);
        return true;
    }

    public int getStudentCount() {
        return students.size();
    }
}

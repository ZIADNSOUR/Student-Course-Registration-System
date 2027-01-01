import java.util.ArrayList;

public class Student {
    private final String studentId;
    private final String fullName;
    private final ArrayList<Course> registeredCourses = new ArrayList<>();

    public Student(String studentId, String fullName) {
        this.studentId = studentId;
        this.fullName = fullName;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public boolean enroll(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        return true;
    }

    public ArrayList<Course> getRegisteredCourses() {
        return new ArrayList<>(registeredCourses);
    }
}

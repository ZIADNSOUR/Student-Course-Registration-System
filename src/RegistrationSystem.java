import java.util.ArrayList;

public class RegistrationSystem {
    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<Course> courses = new ArrayList<>();

    private Student findStudent(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id.trim())) {
                return student;
            }
        }
        return null;
    }

    private Course findCourse(String code) {
        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(code.trim())) {
                return course;
            }
        }
        return null;
    }

    public void addStudent(String id, String name) {
        if (id.trim().isEmpty() || name.trim().isEmpty()) {
            System.out.println("Student ID and full name are required.");
        } else if (findStudent(id) != null) {
            System.out.println("Student already exists.");
        } else {
            students.add(new Student(id.trim(), name.trim()));
            System.out.println("Student added successfully.");
        }
    }

    public void addCourse(String code, String title) {
        if (code.trim().isEmpty() || title.trim().isEmpty()) {
            System.out.println("Course code and title are required.");
        } else if (findCourse(code) != null) {
            System.out.println("Course already exists.");
        } else {
            courses.add(new Course(code.trim(), title.trim()));
            System.out.println("Course added successfully.");
        }
    }

    private void printCourses(ArrayList<Course> list, String emptyMessage) {
        if (list.isEmpty()) {
            System.out.println(emptyMessage);
        }
        for (Course course : list) {
            System.out.println(course.getCourseCode() + " - " + course.getTitle());
        }
    }

    public void displayCourses() {
        printCourses(courses, "No courses available.");
    }

    public void registerCourse(String id, String code) {
        Student student = findStudent(id);
        Course course = findCourse(code);

        if (student == null) {
            System.out.println("Student not found.");
        } else if (course == null) {
            System.out.println("Course not found.");
        } else if (student.enroll(course)) {
            System.out.println("Registration successful.");
        } else {
            System.out.println("Student already registered.");
        }
    }

    public void displayRegisteredCourses(String id) {
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Courses for " + student.getFullName());
        printCourses(student.getRegisteredCourses(), "No registered courses.");
    }
}

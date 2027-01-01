import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistrationSystemTest {
    private final RegistrationSystem system = new RegistrationSystem();
    private static final String COURSE = "SE101 - Software Engineering";

    private String output(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(buffer)) {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString().replace("\r\n", "\n").trim();
    }

    private void prepare() {
        system.addStudent("S1001", "Lina Ali");
        system.addCourse("SE101", "Software Engineering");
    }

    @Test
    void addStudent() {
        assertEquals("Student added successfully.", output(() -> system.addStudent("S1001", "Lina Ali")));
        assertEquals("Courses for Lina Ali\nNo registered courses.",
                output(() -> system.displayRegisteredCourses("S1001")));
    }

    @Test
    void rejectBlankStudent() {
        assertEquals("Student ID and full name are required.", output(() -> system.addStudent("S1", " ")));
        assertEquals("Student not found.", output(() -> system.displayRegisteredCourses("S1")));
    }

    @Test
    void rejectDuplicateStudent() {
        prepare();
        assertEquals("Student already exists.", output(() -> system.addStudent(" s1001 ", "Other")));
    }

    @Test
    void showCatalog() {
        prepare();
        assertEquals(COURSE, output(system::displayCourses));
    }

    @Test
    void rejectBlankCourse() {
        assertEquals("Course code and title are required.", output(() -> system.addCourse("", "Math")));
        assertEquals("No courses available.", output(system::displayCourses));
    }

    @Test
    void rejectDuplicateCourse() {
        prepare();
        assertEquals("Course already exists.", output(() -> system.addCourse("se101", "Other")));
        assertEquals(COURSE, output(system::displayCourses));
    }

    @Test
    void emptyCatalog() {
        assertEquals("No courses available.", output(system::displayCourses));
    }

    @Test
    void successfulRegistration() {
        prepare();
        assertEquals("Registration successful.", output(() -> system.registerCourse("S1001", "SE101")));
        assertEquals("Courses for Lina Ali\n" + COURSE,
                output(() -> system.displayRegisteredCourses("S1001")));
    }

    @Test
    void rejectRepeatEnrollment() {
        prepare();
        system.registerCourse("S1001", "SE101");
        assertEquals("Student already registered.", output(() -> system.registerCourse("s1001", " se101 ")));
        assertEquals("Courses for Lina Ali\n" + COURSE,
                output(() -> system.displayRegisteredCourses("S1001")));
    }

    @Test
    void unknownStudent() {
        prepare();
        assertEquals("Student not found.", output(() -> system.registerCourse("S9", "SE101")));
    }

    @Test
    void unknownCourse() {
        prepare();
        assertEquals("Course not found.", output(() -> system.registerCourse("S1001", "X")));
        assertEquals("Courses for Lina Ali\nNo registered courses.",
                output(() -> system.displayRegisteredCourses("S1001")));
    }

    @Test
    void separateStudents() {
        prepare();
        system.addStudent("S2", "Sam");
        system.registerCourse("S1001", "SE101");
        assertEquals("Courses for Sam\nNo registered courses.",
                output(() -> system.displayRegisteredCourses("S2")));
    }
}

import java.util.Scanner;

public class Main {
    private static String read(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }

    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Student Course Registration ===");
                System.out.println("1. Add student");
                System.out.println("2. Add course");
                System.out.println("3. Display available courses");
                System.out.println("4. Register a student in a course");
                System.out.println("5. Display registered courses");
                System.out.println("6. Exit");
                System.out.print("Choose an option: ");
                if (!input.hasNextLine()) {
                    return;
                }
                String choice = input.nextLine().trim();
                switch (choice) {
                    case "1":
                        String id = read(input, "Student ID: ");
                        String name = read(input, "Full name: ");
                        system.addStudent(id, name);
                        break;
                    case "2":
                        String code = read(input, "Course code: ");
                        String title = read(input, "Course title: ");
                        system.addCourse(code, title);
                        break;
                    case "3":
                        system.displayCourses();
                        break;
                    case "4":
                        String studentId = read(input, "Student ID: ");
                        String courseCode = read(input, "Course code: ");
                        system.registerCourse(studentId, courseCode);
                        break;
                    case "5":
                        system.displayRegisteredCourses(read(input, "Student ID: "));
                        break;
                    case "6":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Choose a number from 1 to 6.");
                }
            }
        }
    }
}

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        // =========================
        // ADMIN LOGIN
        // =========================

        boolean loggedIn = false;

        for (int attempt = 1; attempt <= 3; attempt++) {

            if (Login.authenticate(scanner)) {

                loggedIn = true;
                break;
            }

            System.out.println(
                    "Login attempts remaining: "
                    + (3 - attempt)
            );
        }

        if (!loggedIn) {

            System.out.println(
                    "\nToo many failed attempts. Program closed."
            );

            scanner.close();
            return;
        }

        StudentDAO studentDAO =
                new StudentDAO();

        // =========================
        // MAIN MENU
        // =========================

        while (true) {

            System.out.println(
                    "\n================================="
            );

            System.out.println(
                    "     STUDENT MANAGEMENT SYSTEM"
            );

            System.out.println(
                    "================================="
            );

            System.out.println(
                    "1. Add Student"
            );

            System.out.println(
                    "2. View Students"
            );

            System.out.println(
                    "3. Update Student"
            );

            System.out.println(
                    "4. Delete Student"
            );

            System.out.println(
                    "5. Search Student"
            );

            System.out.println(
                    "6. Exit"
            );

            System.out.println(
                    "================================="
            );

            System.out.print(
                    "Enter your choice: "
            );

            if (!scanner.hasNextInt()) {

                System.out.println(
                        "Please enter a valid number."
                );

                scanner.nextLine();
                continue;
            }

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                // =========================
                // ADD
                // =========================

                case 1:

                    System.out.println(
                            "\n----- ADD STUDENT -----"
                    );

                    System.out.print(
                            "Enter name: "
                    );

                    String addName =
                            scanner.nextLine();

                    String addEmail;

                    while (true) {

                        System.out.print(
                                "Enter email: "
                        );

                        addEmail =
                                scanner.nextLine();

                        if (isValidEmail(addEmail)) {
                            break;
                        }

                        System.out.println(
                                "Invalid email!"
                        );
                    }

                    System.out.print(
                            "Enter age: "
                    );

                    while (!scanner.hasNextInt()) {

                        System.out.println(
                                "Please enter a valid age."
                        );

                        scanner.nextLine();

                        System.out.print(
                                "Enter age: "
                        );
                    }

                    int addAge =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Enter course: "
                    );

                    String addCourse =
                            scanner.nextLine();

                    Student student =
                            new Student(
                                    addName,
                                    addEmail,
                                    addAge,
                                    addCourse
                            );

                    studentDAO.addStudent(
                            student
                    );

                    break;

                // =========================
                // VIEW
                // =========================

                case 2:

                    System.out.println(
                            "\n----- ALL STUDENTS -----"
                    );

                    List<Student> students =
                            studentDAO.getAllStudents();

                    if (students.isEmpty()) {

                        System.out.println(
                                "No students found."
                        );

                    } else {

                        for (Student s : students) {

                            System.out.println(s);
                        }
                    }

                    break;

                // =========================
                // UPDATE
                // =========================

                case 3:

                    System.out.println(
                            "\n----- UPDATE STUDENT -----"
                    );

                    System.out.print(
                            "Enter student ID to update: "
                    );

                    while (!scanner.hasNextInt()) {

                        System.out.println(
                                "Please enter a valid ID."
                        );

                        scanner.nextLine();

                        System.out.print(
                                "Enter student ID to update: "
                        );
                    }

                    int updateId =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Enter new name: "
                    );

                    String updateName =
                            scanner.nextLine();

                    String updateEmail;

                    while (true) {

                        System.out.print(
                                "Enter new email: "
                        );

                        updateEmail =
                                scanner.nextLine();

                        if (isValidEmail(updateEmail)) {
                            break;
                        }

                        System.out.println(
                                "Invalid email!"
                        );
                    }

                    System.out.print(
                            "Enter new age: "
                    );

                    while (!scanner.hasNextInt()) {

                        System.out.println(
                                "Please enter a valid age."
                        );

                        scanner.nextLine();

                        System.out.print(
                                "Enter new age: "
                        );
                    }

                    int updateAge =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Enter new course: "
                    );

                    String updateCourse =
                            scanner.nextLine();

                    Student updatedStudent =
                            new Student(
                                    updateId,
                                    updateName,
                                    updateEmail,
                                    updateAge,
                                    updateCourse
                            );

                    studentDAO.updateStudent(
                            updatedStudent
                    );

                    break;

                // =========================
                // DELETE
                // =========================

                case 4:

                    System.out.println(
                            "\n----- DELETE STUDENT -----"
                    );

                    System.out.print(
                            "Enter student ID to delete: "
                    );

                    while (!scanner.hasNextInt()) {

                        System.out.println(
                                "Please enter a valid ID."
                        );

                        scanner.nextLine();

                        System.out.print(
                                "Enter student ID to delete: "
                        );
                    }

                    int deleteId =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Are you sure? (yes/no): "
                    );

                    String confirmation =
                            scanner.nextLine();

                    if (confirmation.equalsIgnoreCase(
                            "yes")) {

                        studentDAO.deleteStudent(
                                deleteId
                        );

                    } else {

                        System.out.println(
                                "Delete cancelled."
                        );
                    }

                    break;

                // =========================
                // SEARCH
                // =========================

                case 5:

                    System.out.println(
                            "\n----- SEARCH STUDENT -----"
                    );

                    System.out.print(
                            "Enter name, email, or course: "
                    );

                    String keyword =
                            scanner.nextLine();

                    List<Student> results =
                            studentDAO.searchStudents(
                                    keyword
                            );

                    if (results.isEmpty()) {

                        System.out.println(
                                "No matching students found."
                        );

                    } else {

                        System.out.println(
                                "\n----- SEARCH RESULTS -----"
                        );

                        for (Student s : results) {

                            System.out.println(s);
                        }
                    }

                    break;

                // =========================
                // EXIT
                // =========================

                case 6:

                    System.out.println(
                            "\nThank you for using "
                            + "Student Management System!"
                    );

                    scanner.close();

                    return;

                default:

                    System.out.println(
                            "Invalid choice. Please select 1-6."
                    );
            }
        }
    }

    // =========================
    // EMAIL VALIDATION
    // =========================

    private static boolean isValidEmail(
            String email) {

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        );
    }
}
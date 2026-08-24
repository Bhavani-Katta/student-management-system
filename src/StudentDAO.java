import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ADD STUDENT
    public void addStudent(Student student) {

        String sql =
                "INSERT INTO students (name, email, age, course) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setInt(3, student.getAge());
            statement.setString(4, student.getCourse());

            statement.executeUpdate();

            System.out.println(
                    "Student added successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Error while adding student."
            );

            e.printStackTrace();
        }
    }

    // VIEW ALL STUDENTS
    public List<Student> getAllStudents() {

        List<Student> students =
                new ArrayList<>();

        String sql =
                "SELECT * FROM students";

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Student student =
                        new Student(
                                resultSet.getInt("id"),
                                resultSet.getString("name"),
                                resultSet.getString("email"),
                                resultSet.getInt("age"),
                                resultSet.getString("course")
                        );

                students.add(student);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving students."
            );

            e.printStackTrace();
        }

        return students;
    }

    // UPDATE STUDENT
    public void updateStudent(Student student) {

        String sql =
                "UPDATE students " +
                "SET name = ?, email = ?, age = ?, course = ? " +
                "WHERE id = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setInt(3, student.getAge());
            statement.setString(4, student.getCourse());
            statement.setInt(5, student.getId());

            int rows =
                    statement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Student updated successfully!"
                );

            } else {

                System.out.println(
                        "Student ID not found!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while updating student."
            );

            e.printStackTrace();
        }
    }

    // DELETE STUDENT
    public void deleteStudent(int id) {

        String sql =
                "DELETE FROM students WHERE id = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows =
                    statement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Student deleted successfully!"
                );

            } else {

                System.out.println(
                        "Student ID not found!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while deleting student."
            );

            e.printStackTrace();
        }
    }

    // SEARCH STUDENT
    public List<Student> searchStudents(String keyword) {

        List<Student> students =
                new ArrayList<>();

        String sql =
                "SELECT * FROM students " +
                "WHERE name LIKE ? " +
                "OR email LIKE ? " +
                "OR course LIKE ?";

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String searchPattern =
                    "%" + keyword + "%";

            statement.setString(1, searchPattern);
            statement.setString(2, searchPattern);
            statement.setString(3, searchPattern);

            ResultSet resultSet =
                    statement.executeQuery();

            while (resultSet.next()) {

                Student student =
                        new Student(
                                resultSet.getInt("id"),
                                resultSet.getString("name"),
                                resultSet.getString("email"),
                                resultSet.getInt("age"),
                                resultSet.getString("course")
                        );

                students.add(student);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while searching students."
            );

            e.printStackTrace();
        }

        return students;
    }
}
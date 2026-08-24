import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {

    public static boolean authenticate(Scanner scanner) {

        System.out.println();
        System.out.println("=================================");
        System.out.println("          ADMIN LOGIN");
        System.out.println("=================================");

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        String hashedPassword =
                hashPassword(password);

        String sql =
                "SELECT * FROM admins " +
                "WHERE username = ? AND password = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, hashedPassword);

            ResultSet resultSet =
                    statement.executeQuery();

            if (resultSet.next()) {

                System.out.println(
                        "\nLogin successful!"
                );

                return true;

            } else {

                System.out.println(
                        "\nInvalid username or password!"
                );

                return false;
            }

        } catch (SQLException e) {

            System.out.println(
                    "\nDatabase error during login."
            );

            e.printStackTrace();

            return false;
        }
    }

    private static String hashPassword(
            String password) {

        try {

            java.security.MessageDigest md =
                    java.security.MessageDigest
                            .getInstance("SHA-256");

            byte[] hash =
                    md.digest(
                            password.getBytes(
                                    java.nio.charset.StandardCharsets.UTF_8
                            )
                    );

            StringBuilder hexString =
                    new StringBuilder();

            for (byte b : hash) {

                String hex =
                        Integer.toHexString(
                                0xff & b
                        );

                if (hex.length() == 1) {
                    hexString.append('0');
                }

                hexString.append(hex);
            }

            return hexString.toString();

        } catch (
                java.security.NoSuchAlgorithmException e) {

            throw new RuntimeException(e);
        }
    }
}
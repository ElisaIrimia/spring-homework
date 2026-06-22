import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcSelectExample {

    private static final String URL = "jdbc:mysql://localhost:3306/world";
    private static final String USER = "root";
    private static final String PASSWORD = "qwerty12345";

    public static void main(String[] args) {


        String sqlQuery = "SELECT Name, District, Population FROM city WHERE CountryCode = ? AND District = ?";

        try (
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);

                PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)
        ) {

            preparedStatement.setString(1, "USA");
            preparedStatement.setString(2, "California");

            System.out.println("Se execută interogarea în baza de date...");

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                System.out.println("\nOrașe găsite în California (USA):");
                System.out.println("--------------------------------------------------");
                System.out.printf("%-20s | %-15s | %-10s%n", "Nume Oraș", "District", "Populație");
                System.out.println("--------------------------------------------------");

                int count = 0;
                while (resultSet.next()) {
                    String cityName = resultSet.getString("Name");
                    String district = resultSet.getString("District");
                    int population = resultSet.getInt("Population");

                    System.out.printf("%-20s | %-15s | %,10d%n", cityName, district, population);
                    count++;
                }

                System.out.println("--------------------------------------------------");
                System.out.println("Total orașe găsite: " + count);
            }

        } catch (SQLException e) {
            System.err.println("A apărut o eroare la conectare sau executare SQL!");
            e.printStackTrace();
        }
    }
}
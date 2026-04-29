import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class main {
    public static void connect() {
        String url = "jdbc:sqlite:/home/pauduque/IdeaProjects/JDBC/Act14.1/data/database.db";
        try (Connection con = DriverManager.getConnection(url)) {
            System.out.println("Bien");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) throws SQLException {
        connect();
    }
}

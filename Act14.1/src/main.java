import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void test_connection() {
        String url = "jdbc:sqlite:/home/pauduque/IdeaProjects/JDBC/Act14.1/data/database.db";
        try (Connection con = DriverManager.getConnection(url)) {
            System.out.println("Bien");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);
        test_connection();

        String url = "jdbc:sqlite:/home/pauduque/IdeaProjects/JDBC/Act14.1/data/database.db";
        Connection con = DriverManager.getConnection(url);

        String insert = "INSERT INTO cotxes values('Toyota', 'Gris', 10)";
        String select = "SELECT * FROM cotxes";

        PreparedStatement query_insert = con.prepareStatement(insert);
        query_insert.execute();

        PreparedStatement query_select = con.prepareStatement(select);
        System.out.println();

    }
}

import Club_sportif.DAO.DatabaseConnection;
import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Connexion PostgreSQL réussie !");
            }

        } catch (Exception e) {
            System.out.println("❌ Connexion échouée");
            e.printStackTrace();
        }
    }
}

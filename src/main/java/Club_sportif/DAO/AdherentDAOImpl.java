package Club_sportif.DAO;
import Club_sportif.model.Adherent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AdherentDAOImpl implements AdherentDAO {

    @Override
    public List<Adherent> getAll() {
        List<Adherent> list = new ArrayList<>();
        String sql = "SELECT * FROM adherent";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Adherent a = new Adherent(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("telephone")
                );
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Adherent getById(int id) {
        String sql = "SELECT * FROM adherent WHERE id = ?";
        Adherent a = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                a = new Adherent(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("telephone")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return a;
    }

    @Override
    public boolean save(Adherent adherent) {
        String sql = "INSERT INTO adherent (nom, prenom, email, telephone) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, adherent.getNom());
            ps.setString(2, adherent.getPrenom());
            ps.setString(3, adherent.getEmail());
            ps.setString(4, adherent.getTelephone());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean update(Adherent adherent) {
        String sql = "UPDATE adherent SET nom=?, prenom=?, email=?, telephone=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, adherent.getNom());
            ps.setString(2, adherent.getPrenom());
            ps.setString(3, adherent.getEmail());
            ps.setString(4, adherent.getTelephone());
            ps.setInt(5, adherent.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM adherent WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}

package Club_sportif.DAO;
import Club_sportif.model.Entraineur;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EntraineurDAOImpl implements EntraineurDAO {

    @Override
    public List<Entraineur> findAll() {
        List<Entraineur> list = new ArrayList<>();
        String sql = "SELECT * FROM entraineur";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Entraineur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("specialite")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }

    @Override
    public Entraineur findById(int id) {
        String sql = "SELECT * FROM entraineur WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Entraineur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("specialite")
                );
            }

        } catch (Exception e) { e.printStackTrace(); }

        return null;
    }

    @Override
    public boolean save(Entraineur e) {
        String sql = "INSERT INTO entraineur(nom, specialite) VALUES(?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getNom());
            ps.setString(2, e.getSpecialite());
            ps.executeUpdate();

        } catch (Exception ex) { ex.printStackTrace(); }
        return false;
    }

    @Override
    public boolean update(Entraineur e) {
        String sql = "UPDATE entraineur SET nom=?, specialite=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getNom());
            ps.setString(2, e.getSpecialite());
            ps.setInt(3, e.getId());
            ps.executeUpdate();

        } catch (Exception ex) { ex.printStackTrace(); }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM entraineur WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception ex) { ex.printStackTrace(); }
        return false;
    }

    @Override
    public List<Entraineur> getAll() {
        return List.of();
    }

    @Override
    public Entraineur getById(int id) {
        return null;
    }
}


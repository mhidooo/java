package Club_sportif.DAO;

import Club_sportif.model.Seance;
import Club_sportif.model.TypeSeance;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeanceDAOImpl implements SeanceDAO {

    // 🔹 FIND ALL
    @Override
    public List<Seance> findAll() {
        List<Seance> list = new ArrayList<>();
        String sql = "SELECT * FROM seance";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Seance s = new Seance(
                        rs.getInt("id"),
                        TypeSeance.valueOf(rs.getString("type")),
                        rs.getTimestamp("date").toLocalDateTime(),
                        rs.getInt("duree_minutes"),
                        rs.getInt("capacite_max"),
                        rs.getInt("entraineur_id")
                );
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 FIND BY ID
    @Override
    public Seance findById(int id) {
        String sql = "SELECT * FROM seance WHERE id=?";
        Seance s = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Seance(
                        rs.getInt("id"),
                        TypeSeance.valueOf(rs.getString("type")),
                        rs.getTimestamp("date").toLocalDateTime(),
                        rs.getInt("duree_minutes"),
                        rs.getInt("capacite_max"),
                        rs.getInt("entraineur_id")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return s;
    }

    // 🔹 SAVE
    @Override
    public boolean save(Seance s) {
        String sql = """
            INSERT INTO seance(type, date, duree_minutes, capacite_max, entraineur_id)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getType().name());
            ps.setTimestamp(2, Timestamp.valueOf(s.getDate()));
            ps.setInt(3, s.getDureeMinutes());
            ps.setInt(4, s.getCapaciteMax());
            ps.setInt(5, s.getEntraineurId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 UPDATE
    @Override
    public boolean update(Seance s) {
        String sql = """
            UPDATE seance
            SET type=?, date=?, duree_minutes=?, capacite_max=?, entraineur_id=?
            WHERE id=?
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getType().name());
            ps.setTimestamp(2, Timestamp.valueOf(s.getDate()));
            ps.setInt(3, s.getDureeMinutes());
            ps.setInt(4, s.getCapaciteMax());
            ps.setInt(5, s.getEntraineurId());
            ps.setInt(6, s.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 DELETE
    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM seance WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 ALIAS METHODS (optionnel)
    @Override
    public List<Seance> getAll() {
        return findAll();
    }

    @Override
    public Seance getById(int id) {
        return findById(id);
    }
}

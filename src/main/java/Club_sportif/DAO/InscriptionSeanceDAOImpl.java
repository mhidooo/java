package Club_sportif.DAO;

import Club_sportif.model.InscriptionSeance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class InscriptionSeanceDAOImpl implements InscriptionSeanceDAO {

    @Override
    public List<InscriptionSeance> findAll() {
        List<InscriptionSeance> list = new ArrayList<>();
        String sql = "SELECT * FROM inscription_seance";

        try (Connection conn = DatabaseConnection.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        list.add(new InscriptionSeance(
                                rs.getInt("id"),
                                rs.getInt("seance_id"),
                                rs.getInt("adherent_id"),
                                rs.getTimestamp("date_inscription").toLocalDateTime()
                        ));
                    }

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public InscriptionSeance findById(int id) {
        String sql = "SELECT * FROM inscription_seance WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new InscriptionSeance(
                        rs.getInt("id"),
                        rs.getInt("seance_id"),
                        rs.getInt("adherent_id"),
                        rs.getTimestamp("date_inscription").toLocalDateTime()
                );
            }

        } catch (Exception e) { e.printStackTrace(); }

        return null;
    }

    @Override
    public boolean save(InscriptionSeance i) {
        String sql = "INSERT INTO inscription_seance(seance_id, adherent_id, date_inscription) VALUES(?,?,?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, i.getSeanceId());
            ps.setInt(2, i.getAdherentId());
            ps.setTimestamp(3, Timestamp.valueOf(i.getDateInscription()));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("⚠️ Échec : adhérent déjà inscrit à cette séance.");
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM inscription_seance WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public List<InscriptionSeance> getBySeance(int seanceId) {
        return List.of();
    }

    @Override
    public List<InscriptionSeance> getByAdherent(int adherentId) {
        return List.of();
    }

    @Override
    public List<InscriptionSeance> getAll() {
        return List.of();
    }

    @Override
    public boolean save(int adherentId, int seanceId) {
        return false;
    }
}


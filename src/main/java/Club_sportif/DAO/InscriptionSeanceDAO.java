package Club_sportif.DAO;
import Club_sportif.model.InscriptionSeance;
import java.util.List;

public interface InscriptionSeanceDAO {
    List<InscriptionSeance> findAll();
    InscriptionSeance findById(int id);
    boolean save(InscriptionSeance inscription);
    boolean delete(int id);

    List<InscriptionSeance> getBySeance(int seanceId);

    List<InscriptionSeance> getByAdherent(int adherentId);

    List<InscriptionSeance> getAll();

    boolean save(int adherentId, int seanceId);
}

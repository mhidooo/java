package Club_sportif.DAO;
import Club_sportif.model.Adherent;
import java.util.List;

public interface AdherentDAO {

    List<Adherent> getAll();

    Adherent getById(int id);

    boolean save(Adherent adherent);

    boolean update(Adherent adherent);

    boolean delete(int id);
}


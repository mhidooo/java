package Club_sportif.DAO;
import Club_sportif.model.Entraineur;
import java.util.List;

public interface EntraineurDAO {
    List<Entraineur> findAll();
    Entraineur findById(int id);
    boolean save(Entraineur entraineur);
    boolean update(Entraineur entraineur);
    boolean delete(int id);

    List<Entraineur> getAll();

    Entraineur getById(int id);
}


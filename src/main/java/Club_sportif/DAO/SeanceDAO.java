package Club_sportif.DAO;

import Club_sportif.model.Seance;

import java.sql.SQLException;
import java.util.List;

public interface SeanceDAO {
    List<Seance> findAll();
    Seance findById(int id);
    boolean save(Seance seance) throws SQLException;
    boolean update(Seance seance);
    boolean delete(int id);

    List<Seance> getAll();

    Seance getById(int id);
}

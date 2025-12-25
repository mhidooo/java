package Club_sportif.service;

import Club_sportif.DAO.SeanceDAO;
import Club_sportif.model.Seance;

import java.sql.SQLException;
import java.util.List;

public class SeanceService {

    private SeanceDAO seanceDAO = new SeanceDAO() {
        @Override
        public List<Seance> findAll() {
            return List.of();
        }

        @Override
        public Seance findById(int id) {
            return null;
        }

        @Override
        public boolean save(Seance seance) {
            return false;
        }

        @Override
        public boolean update(Seance seance) {
            return false;
        }

        @Override
        public boolean delete(int id) {
            return false;
        }

        @Override
        public List<Seance> getAll() {
            return List.of();
        }

        @Override
        public Seance getById(int id) {
            return null;
        }
    };

    public List<Seance> getAllSeances() {
        return seanceDAO.getAll();
    }

    public Seance getSeanceById(int id) {
        return seanceDAO.getById(id);
    }

    public boolean ajouterSeance(Seance s) throws SQLException {
        return seanceDAO.save(s);
    }

    public boolean modifierSeance(Seance s) {
        return seanceDAO.update(s);
    }

    public boolean supprimerSeance(int id) {
        return seanceDAO.delete(id);
    }

    public Iterable<Object> findAll() {
        return null;
    }

    public boolean save(Seance s) {
        return false;
    }

    public boolean update(Seance s) {
        return false;
    }

    public boolean delete(int id) {
        return false;
    }

    public Seance findById(int id) {
        return null;
    }
}


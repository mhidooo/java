package Club_sportif.service;

import Club_sportif.DAO.AdherentDAO;
import Club_sportif.DAO.AdherentDAOImpl;
import Club_sportif.model.Adherent;

import java.util.List;

public class AdherentService {

    private AdherentDAO DAO = new AdherentDAOImpl();

    public List<Adherent> findAll() {
        return List.of();
    }

    public Adherent findById(int id) {
        return null;

    }

    public boolean save(Adherent a) {
        return DAO.save(a);
    }

    public boolean update(Adherent a) {
        return DAO.update(a);
    }

    public boolean delete(int id) {
        return DAO.delete(id);
    }
}


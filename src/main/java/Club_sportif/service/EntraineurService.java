package Club_sportif.service;

import Club_sportif.DAO.EntraineurDAO;
import Club_sportif.model.Entraineur;

import java.util.List;

public class EntraineurService {

    private EntraineurDAO entraineurDAO = new EntraineurDAO() {
        @Override
        public List<Entraineur> findAll() {
            return List.of();
        }

        @Override
        public Entraineur findById(int id) {
            return null;
        }

        @Override
        public boolean save(Entraineur entraineur) {

            return false;
        }

        @Override
        public boolean update(Entraineur entraineur) {

            return false;
        }

        @Override
        public boolean delete(int id) {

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
    };

    public List<Entraineur> getAllEntraineurs() {
        return entraineurDAO.getAll();
    }

    public Entraineur getEntraineurById(int id) {
        return entraineurDAO.getById(id);
    }

    public boolean ajouterEntraineur(Entraineur e) {
        return entraineurDAO.save(e);
    }

    public boolean modifierEntraineur(Entraineur e) {
        return entraineurDAO.update(e);
    }

    public boolean supprimerEntraineur(int id) {
        return entraineurDAO.delete(id);
    }

    public Entraineur findById(int id) {
        return null;
    }


    public boolean delete(int id) {
        return false;
    }

    public boolean update(Entraineur e) {
        return false;
    }

    public boolean save(Entraineur e) {
        return false;
    }

    public Iterable<Object> findAll() {
        return null;
    }
}


package Club_sportif.service;

import Club_sportif.DAO.InscriptionSeanceDAO;
import Club_sportif.model.InscriptionSeance;

import java.util.List;

public class InscriptionService {

    private InscriptionSeanceDAO inscriptionDAO = new InscriptionSeanceDAO() {
        @Override
        public List<InscriptionSeance> findAll() {
            return List.of();
        }

        @Override
        public InscriptionSeance findById(int id) {
            return null;
        }

        @Override
        public boolean save(InscriptionSeance inscription) {

            return false;
        }

        @Override
        public boolean delete(int id) {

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
    };

    void DAO() {

    }

    public List<InscriptionSeance> getAllInscriptions() {
        return inscriptionDAO.getAll();
    }

    public List<InscriptionSeance> getInscriptionsByAdherent(int adherentId) {
        return inscriptionDAO.getByAdherent(adherentId);
    }

    public List<InscriptionSeance> getInscriptionsBySeance(int seanceId) {
        return inscriptionDAO.getBySeance(seanceId);
    }

    public boolean inscrireAdherent(int adherentId, int seanceId) {
        return inscriptionDAO.save(adherentId, seanceId);
    }

    public boolean annulerInscription(int id) {
        return inscriptionDAO.delete(id);
    }

    public Iterable<Object> findAll() {
        return null;
    }

    public boolean save(InscriptionSeance i) {
        return false;
    }

    public boolean update(InscriptionSeance i) {
        return false;
    }

    public boolean delete(int id) {
        return false;
    }

    public InscriptionSeance findById(int id) {
        return null;
    }
}


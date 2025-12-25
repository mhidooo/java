package Club_sportif.model;

import java.time.LocalDateTime;

public class InscriptionSeance {

    private int id;
    private int adherentId;
    private int seanceId;
    private LocalDateTime dateInscription;

    // 🔹 POUR INSERT (sans id)
    public InscriptionSeance(int adherentId, int seanceId, LocalDateTime dateInscription) {
        this.adherentId = adherentId;
        this.seanceId = seanceId;
        this.dateInscription = dateInscription;
    }

    // 🔹 POUR SELECT / UPDATE (avec id)
    public InscriptionSeance(int id, int adherentId, int seanceId, LocalDateTime dateInscription) {
        this.id = id;
        this.adherentId = adherentId;
        this.seanceId = seanceId;
        this.dateInscription = dateInscription;
    }

    public int getId() {
        return id;
    }

    public int getAdherentId() {
        return adherentId;
    }

    public int getSeanceId() {
        return seanceId;
    }

    public LocalDateTime getDateInscription() {
        return dateInscription;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAdherentId(int adherentId) {
        this.adherentId = adherentId;
    }

    public void setSeanceId(int seanceId) {
        this.seanceId = seanceId;
    }

    public void setDateInscription(LocalDateTime dateInscription) {
        this.dateInscription = dateInscription;
    }

    @Override
    public String toString() {
        return "InscriptionSeance{" +
                "id=" + id +
                ", adherentId=" + adherentId +
                ", seanceId=" + seanceId +
                ", dateInscription=" + dateInscription +
                '}';
    }
}

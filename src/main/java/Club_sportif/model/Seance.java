package Club_sportif.model;

import java.time.LocalDateTime;

public class Seance {

    private int id;
    private TypeSeance type;
    private LocalDateTime date;
    private int dureeMinutes;
    private int capaciteMax;
    private int entraineurId;

    // 🔹 POUR INSERT (sans id)
    public Seance(TypeSeance type, LocalDateTime date,
                  int dureeMinutes, int capaciteMax, int entraineurId) {
        this.type = type;
        this.date = date;
        this.dureeMinutes = dureeMinutes;
        this.capaciteMax = capaciteMax;
        this.entraineurId = entraineurId;
    }

    // 🔹 POUR SELECT / UPDATE (avec id)
    public Seance(int id, TypeSeance type, LocalDateTime date,
                  int dureeMinutes, int capaciteMax, int entraineurId) {
        this.id = id;
        this.type = type;
        this.date = date;
        this.dureeMinutes = dureeMinutes;
        this.capaciteMax = capaciteMax;
        this.entraineurId = entraineurId;
    }

    public int getId() {
        return id;
    }

    public TypeSeance getType() {
        return type;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public int getCapaciteMax() {
        return capaciteMax;
    }

    public int getEntraineurId() {
        return entraineurId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setType(TypeSeance type) {
        this.type = type;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setDureeMinutes(int dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }

    public void setCapaciteMax(int capaciteMax) {
        this.capaciteMax = capaciteMax;
    }

    public void setEntraineurId(int entraineurId) {
        this.entraineurId = entraineurId;
    }

    @Override
    public String toString() {
        return "Seance{" +
                "id=" + id +
                ", type=" + type +
                ", date=" + date +
                ", dureeMinutes=" + dureeMinutes +
                ", capaciteMax=" + capaciteMax +
                ", entraineurId=" + entraineurId +
                '}';
    }
}

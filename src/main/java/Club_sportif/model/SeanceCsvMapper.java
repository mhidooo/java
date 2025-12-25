package Club_sportif.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Mapper CSV <-> Seance
 * Format CSV utilisé : id;TYPE;dateISO;dureeMinutes;capaciteMax;entraineurId
 * Exemple de ligne :
 * 1;YOGA;2025-12-03T18:30:00;60;20;3
 */
public class SeanceCsvMapper implements CsvMapper<Seance> {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    @Override
    public String toCsv(Seance s) {
        // s.getId(), s.getType().name(), s.getDate().format(...), s.getDureeMinutes(), s.getCapaciteMax(), s.getEntraineurId()
        return String.join(";",
                String.valueOf(s.getId()),
                s.getType().name(),
                s.getDate().format(FORMAT),
                String.valueOf(s.getDureeMinutes()),
                String.valueOf(s.getEntraineurId())
        );
    }

    @Override
    public Seance fromCsv(String line) {
        try {
            String[] parts = line.split(";", -1);
            if (parts.length < 5) {
                throw new IllegalArgumentException("Ligne CSV invalide (colonnes insuffisantes): " + line);
            }

            int id = Integer.parseInt(parts[0].trim());
            TypeSeance type = TypeSeance.valueOf(parts[1].trim());
            LocalDateTime date = LocalDateTime.parse(parts[2].trim(), FORMAT);
            int dureeMinutes = Integer.parseInt(parts[3].trim());
            int capaciteMax = Integer.parseInt(parts[4].trim());
            int entraineurId = 0;
            if (parts.length > 5 && !parts[5].trim().isEmpty()) {
                entraineurId = Integer.parseInt(parts[5].trim());
            }

            // Assure-toi que ton constructeur Seance correspond à : Seance(int id, TypeSeance type, LocalDateTime date, int dureeMinutes, int capaciteMax, int entraineurId)
            return new Seance( id, type, date, dureeMinutes,capaciteMax, entraineurId);

        } catch (Exception e) {
            throw new IllegalArgumentException("Erreur de parsing CSV pour Seance : '" + line + "'", e);
        }
    }
}

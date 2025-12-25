package Club_sportif.controller;

import Club_sportif.model.Seance;
import Club_sportif.model.TypeSeance;
import Club_sportif.service.SeanceService;

import java.time.LocalDateTime;

public class SeanceController {

    private SeanceService service = new SeanceService();

    public void afficherTous() {
        service.findAll().forEach(System.out::println);
    }

    // 🔹 AJOUT
    public void ajouter(TypeSeance type, LocalDateTime date,
                        int dureeMinutes, int capaciteMax, int entraineurId) {

        Seance s = new Seance(type, date, dureeMinutes, capaciteMax, entraineurId);

        if (service.save(s)) {
            System.out.println("✔ Séance ajoutée");
        } else {
            System.out.println("❌ Erreur ajout séance");
        }
    }

    // 🔹 MODIFICATION
    public void modifier(int id, TypeSeance type, LocalDateTime date,
                         int dureeMinutes, int capaciteMax, int entraineurId) {

        Seance s = new Seance(id, type, date, dureeMinutes, capaciteMax, entraineurId);

        if (service.update(s)) {
            System.out.println("✔ Séance modifiée");
        } else {
            System.out.println("❌ Erreur modification séance");
        }
    }

    // 🔹 SUPPRESSION
    public void supprimer(int id) {
        if (service.delete(id)) {
            System.out.println("✔ Séance supprimée");
        } else {
            System.out.println("❌ Erreur suppression séance");
        }
    }

    // 🔹 RECHERCHE PAR ID
    public void afficherParId(int id) {
        Seance s = service.findById(id);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("❌ Séance non trouvée");
        }
    }
}

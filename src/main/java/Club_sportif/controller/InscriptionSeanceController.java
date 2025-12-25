package Club_sportif.controller;

import Club_sportif.model.InscriptionSeance;
import Club_sportif.service.InscriptionService;

import java.time.LocalDateTime;

public class InscriptionSeanceController {

    private final InscriptionService service = new InscriptionService();

    // 🔹 Afficher toutes les inscriptions
    public void afficherTous() {
        service.findAll().forEach(System.out::println);
    }

    // 🔹 Ajouter une inscription (ID généré par la BD)
    public void ajouter(int adherentId, int seanceId) {

        InscriptionSeance inscription =
                new InscriptionSeance(adherentId, seanceId, LocalDateTime.now());

        if (service.save(inscription)) {
            System.out.println("✔ Inscription ajoutée");
        } else {
            System.out.println("❌ Erreur lors de l'ajout");
        }
    }

    // 🔹 Modifier une inscription existante
    public void modifier(int id, int adherentId, int seanceId, LocalDateTime dateInscription) {

        InscriptionSeance inscription =
                new InscriptionSeance(id, adherentId, seanceId, dateInscription);

        if (service.update(inscription)) {
            System.out.println("✔ Inscription modifiée");
        } else {
            System.out.println("❌ Erreur lors de la modification");
        }
    }

    // 🔹 Supprimer une inscription
    public void supprimer(int id) {
        if (service.delete(id)) {
            System.out.println("✔ Inscription supprimée");
        } else {
            System.out.println("❌ Erreur lors de la suppression");
        }
    }

    // 🔹 Afficher une inscription par ID
    public void afficherParId(int id) {
        InscriptionSeance inscription = service.findById(id);

        if (inscription != null) {
            System.out.println(inscription);
        } else {
            System.out.println("❌ Inscription introuvable");
        }
    }
}

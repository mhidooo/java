package Club_sportif.controller;

import Club_sportif.model.Adherent;
import Club_sportif.service.AdherentService;

public class AdherentController {

    private AdherentService service = new AdherentService();

    public void afficherTous() {
        service.findAll().forEach(System.out::println);
    }

    public void ajouter(String nom, String prenom, String email, String telephone) {
        Adherent a;
        a = new Adherent(nom, prenom, email, telephone);

        if (service.save(a)) {
            System.out.println("✔ Adhérent ajouté");
        } else {
            System.out.println("❌ Erreur ajout adhérent");
        }
    }

    public void modifier(int id, String nom, String prenom, String email, String telephone) {
        Adherent a = new Adherent(id, nom, prenom, email, telephone);

        if (service.update(a)) {
            System.out.println("✔ Adhérent modifié");
        } else {
            System.out.println("❌ Erreur modification");
        }
    }

    public void supprimer(int id) {
        if (service.delete(id)) {
            System.out.println("✔ Adhérent supprimé");
        } else {
            System.out.println("❌ Erreur suppression");
        }
    }
}

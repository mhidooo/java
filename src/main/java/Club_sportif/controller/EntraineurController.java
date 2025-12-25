package Club_sportif.controller;

import Club_sportif.model.Entraineur;
import Club_sportif.service.EntraineurService;

public class EntraineurController {

    private EntraineurService service = new EntraineurService();

    public void afficherTous() {
        service.findAll().forEach(System.out::println);
    }

    public void ajouter(String nom, String specialite, String email, String telephone) {
        Entraineur e = new Entraineur(nom, specialite, email, telephone);

        if (service.save(e)) {
            System.out.println("✔ Entraîneur ajouté");
        } else {
            System.out.println("❌ Erreur ajout entraîneur");
        }
    }

    public void modifier(int id, String nom, String specialite, String email, String telephone) {
        Entraineur e = new Entraineur(nom, specialite, email, telephone);

        if (service.update(e)) {
            System.out.println("✔ Entraîneur modifié");
        } else {
            System.out.println("❌ Erreur modification entraîneur");
        }
    }

    public void supprimer(int id) {
        if (service.delete(id)) {
            System.out.println("✔ Entraîneur supprimé");
        } else {
            System.out.println("❌ Erreur suppression entraîneur");
        }
    }

    public void afficherParId(int id) {
        Entraineur e = service.findById(id);
        if (e != null) {
            System.out.println(e);
        } else {
            System.out.println("❌ Entraîneur non trouvé");
        }
    }
}


package gestion;

import java.util.ArrayList;
import medical.RendezVous;

public class GestionRendezVous {
    private ArrayList<RendezVous> rendezVousList;

    public GestionRendezVous() {
        rendezVousList = new ArrayList<>();
    }

    public GestionRendezVous(ArrayList<RendezVous> rendezVousList) {
        this.rendezVousList = rendezVousList;
    }

    public ArrayList<RendezVous> getRendezVousList() {
        return rendezVousList;
    }

    public void ajouterRendezVous(RendezVous r) {
        if (chercherRendezVous(r.getIdRendezVous()) == null) {
            rendezVousList.add(r);
            System.out.println("Rendez-vous ajoute avec succes.");
        } else {
            System.out.println("Ce rendez-vous existe deja.");
        }
    }

    public RendezVous chercherRendezVous(int id) {
        for (RendezVous r : rendezVousList) {
            if (r.getIdRendezVous() == id) {
                return r;
            }
        }
        return null;
    }

    public void modifierRendezVous(int id, RendezVous nouveauRendezVous) {
        RendezVous r = chercherRendezVous(id);

        if (r != null) {
            r.setDate(nouveauRendezVous.getDate());
            r.setHeure(nouveauRendezVous.getHeure());
            r.setPatient(nouveauRendezVous.getPatient());
            r.setMedecin(nouveauRendezVous.getMedecin());
            r.setStatut(nouveauRendezVous.getStatut());

            System.out.println("Rendez-vous modifie avec succes.");
        } else {
            System.out.println("Rendez-vous introuvable.");
        }
    }

    public void supprimerRendezVous(int id) {
        RendezVous r = chercherRendezVous(id);

        if (r != null) {
            rendezVousList.remove(r);
            System.out.println("Rendez-vous supprime avec succes.");
        } else {
            System.out.println("Rendez-vous introuvable.");
        }
    }

    public void afficherRendezVous() {
        if (rendezVousList.isEmpty()) {
            System.out.println("Aucun rendez-vous enregistre.");
        } else {
            for (RendezVous r : rendezVousList) {
                System.out.println("--------------------");
                System.out.println(r);
            }
        }
    }

    public String toString() {
        return rendezVousList.toString();
    }
}

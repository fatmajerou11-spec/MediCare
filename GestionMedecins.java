
package gestion;

import java.util.ArrayList;
import personne.Medecin;

public class GestionMedecins {
    private ArrayList<Medecin> medecins;

    public GestionMedecins() {
        medecins = new ArrayList<>();
    }

    public GestionMedecins(ArrayList<Medecin> medecins) {
        this.medecins = medecins;
    }

    public ArrayList<Medecin> getMedecins() {
        return medecins;
    }

    public void ajouterMedecin(Medecin m) {
        if (chercherMedecin(m.getCin()) == null) {
            medecins.add(m);
            System.out.println("Medecin ajoute avec succes.");
        } else {
            System.out.println("Ce medecin existe deja.");
        }
    }

    public Medecin chercherMedecin(String cin) {
        for (Medecin m : medecins) {
            if (m.getCin().equals(cin)) {
                return m;
            }
        }
        return null;
    }

    public void modifierMedecin(String cin, Medecin nouveauMedecin) {
        Medecin m = chercherMedecin(cin);

        if (m != null) {
            m.setNom(nouveauMedecin.getNom());
            m.setPrenom(nouveauMedecin.getPrenom());
            m.setTelephone(nouveauMedecin.getTelephone());
            m.setAdresse(nouveauMedecin.getAdresse());
            m.setSpecialite(nouveauMedecin.getSpecialite());
            m.setDisponibilite(nouveauMedecin.getDisponibilite());

            System.out.println("Medecin modifie avec succes.");
        } else {
            System.out.println("Medecin introuvable.");
        }
    }

    public void supprimerMedecin(String cin) {
        Medecin m = chercherMedecin(cin);

        if (m != null) {
            medecins.remove(m);
            System.out.println("Medecin supprime avec succes.");
        } else {
            System.out.println("Medecin introuvable.");
        }
    }

    public void afficherMedecins() {
        if (medecins.isEmpty()) {
            System.out.println("Aucun medecin enregistre.");
        } else {
            for (Medecin m : medecins) {
                System.out.println("--------------------");
                System.out.println(m);
            }
        }
    }

    public String toString() {
        return medecins.toString();
    }
}

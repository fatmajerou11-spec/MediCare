
package personne;

import enums.Specialite;

public class Medecin extends Personne {
    private Specialite specialite;
    private String disponibilite;

    public Medecin() {
        super();
        specialite = Specialite.GENERALISTE;
        disponibilite = "";
    }

    public Medecin(String cin, String nom, String prenom,
                   String telephone, Adresse adresse,
                   Specialite specialite, String disponibilite) {
        super(cin, nom, prenom, telephone, adresse);
        this.specialite = specialite;
        this.disponibilite = disponibilite;
    }

    public Specialite getSpecialite() {
        return specialite;
    }

    public void setSpecialite(Specialite specialite) {
        this.specialite = specialite;
    }

    public String getDisponibilite() {
        return disponibilite;
    }

    public void setDisponibilite(String disponibilite) {
        this.disponibilite = disponibilite;
    }

    public void afficherInfos() {
        System.out.println("=== MEDECIN ===");
        System.out.println(super.toString());
        System.out.println("Specialite : " + specialite);
        System.out.println("Disponibilite : " + disponibilite);
    }

    public String toString() {
        return super.toString() +
               "\nSpecialite : " + specialite +
               "\nDisponibilite : " + disponibilite;
    }
}

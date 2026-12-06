
package personne;

public abstract class Personne {
    private String cin;
    private String nom;
    private String prenom;
    private String telephone;
    private Adresse adresse;

    public Personne() {
        cin = "";
        nom = "";
        prenom = "";
        telephone = "";
        adresse = new Adresse();
    }

    public Personne(String cin, String nom, String prenom,
                    String telephone, Adresse adresse) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.adresse = adresse;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public abstract void afficherInfos();

    public String toString() {
        return "CIN : " + cin +
               "\nNom : " + nom +
               "\nPrenom : " + prenom +
               "\nTelephone : " + telephone +
               "\nAdresse : " + adresse;
    }
}

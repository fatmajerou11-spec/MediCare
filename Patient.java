
package personne;

public class Patient extends Personne {
    private String dateNaissance;
    private String groupeSanguin;

    public Patient() {
        super();
        dateNaissance = "";
        groupeSanguin = "";
    }

    public Patient(String cin, String nom, String prenom,
                   String telephone, Adresse adresse,
                   String dateNaissance, String groupeSanguin) {
        super(cin, nom, prenom, telephone, adresse);
        this.dateNaissance = dateNaissance;
        this.groupeSanguin = groupeSanguin;
    }

    public String getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public void afficherInfos() {
        System.out.println("=== PATIENT ===");
        System.out.println(super.toString());
        System.out.println("Date de naissance : " + dateNaissance);
        System.out.println("Groupe sanguin : " + groupeSanguin);
    }

    public String toString() {
        return super.toString() +
               "\nDate de naissance : " + dateNaissance +
               "\nGroupe sanguin : " + groupeSanguin;
    }
}

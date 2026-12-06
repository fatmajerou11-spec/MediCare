
package personne;

public class Administrateur extends Personne {
    private String login;
    private String motDePasse;

    public Administrateur() {
        super();
        login = "";
        motDePasse = "";
    }

    public Administrateur(String cin, String nom, String prenom,
                          String telephone, Adresse adresse,
                          String login, String motDePasse) {
        super(cin, nom, prenom, telephone, adresse);
        this.login = login;
        this.motDePasse = motDePasse;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public void afficherInfos() {
        System.out.println("=== ADMINISTRATEUR ===");
        System.out.println(super.toString());
        System.out.println("Login : " + login);
    }

    public String toString() {
        return super.toString() +
               "\nLogin : " + login;
    }
}

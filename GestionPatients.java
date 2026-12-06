
package gestion;

import java.util.ArrayList;
import personne.Patient;

public class GestionPatients {
    private ArrayList<Patient> patients;

    public GestionPatients() {
        patients = new ArrayList<>();
    }

    public GestionPatients(ArrayList<Patient> patients) {
        this.patients = patients;
    }

    public ArrayList<Patient> getPatients() {
        return patients;
    }

    public void ajouterPatient(Patient p) {
        if (chercherPatient(p.getCin()) == null) {
            patients.add(p);
            System.out.println("Patient ajoute avec succes.");
        } else {
            System.out.println("Ce patient existe deja.");
        }
    }

    public Patient chercherPatient(String cin) {
        for (Patient p : patients) {
            if (p.getCin().equals(cin)) {
                return p;
            }
        }
        return null;
    }

    public void modifierPatient(String cin, Patient nouveauPatient) {
        Patient p = chercherPatient(cin);

        if (p != null) {
            p.setNom(nouveauPatient.getNom());
            p.setPrenom(nouveauPatient.getPrenom());
            p.setTelephone(nouveauPatient.getTelephone());
            p.setAdresse(nouveauPatient.getAdresse());
            p.setDateNaissance(nouveauPatient.getDateNaissance());
            p.setGroupeSanguin(nouveauPatient.getGroupeSanguin());

            System.out.println("Patient modifie avec succes.");
        } else {
            System.out.println("Patient introuvable.");
        }
    }

    public void supprimerPatient(String cin) {
        Patient p = chercherPatient(cin);

        if (p != null) {
            patients.remove(p);
            System.out.println("Patient supprime avec succes.");
        } else {
            System.out.println("Patient introuvable.");
        }
    }

    public void afficherPatients() {
        if (patients.isEmpty()) {
            System.out.println("Aucun patient enregistre.");
        } else {
            for (Patient p : patients) {
                System.out.println("--------------------");
                System.out.println(p);
            }
        }
    }

    public String toString() {
        return patients.toString();
    }
}

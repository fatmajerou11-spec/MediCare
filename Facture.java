
package medical;

import interfaces.Facturable;
import personne.Patient;

public class Facture implements Facturable {
    private int idFacture;
    private Patient patient;
    private double montant;
    private String date;
    private boolean payee;

    public Facture() {
        idFacture = 0;
        patient = new Patient();
        montant = 0;
        date = "";
        payee = false;
    }

    public Facture(int idFacture, Patient patient,
                   double montant, String date, boolean payee) {
        this.idFacture = idFacture;
        this.patient = patient;
        this.montant = montant;
        this.date = date;
        this.payee = payee;
    }

    public int getIdFacture() {
        return idFacture;
    }

    public void setIdFacture(int idFacture) {
        this.idFacture = idFacture;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isPayee() {
        return payee;
    }

    public void setPayee(boolean payee) {
        this.payee = payee;
    }

    public double calculerTotal() {
        return montant;
    }

    public void afficherFacture() {
        System.out.println("===== FACTURE MEDICALE =====");
        System.out.println("Numero : " + idFacture);
        System.out.println("Patient : " + patient.getNom() + " " +
                           patient.getPrenom());
        System.out.println("Date : " + date);
        System.out.println("Montant : " + calculerTotal() + " DT");
        System.out.println("Statut : " + (payee ? "Payee" : "Non payee"));
    }

    public String toString() {
        return "Facture numero : " + idFacture +
               "\nPatient : " + patient.getNom() + " " + patient.getPrenom() +
               "\nMontant : " + montant + " DT" +
               "\nDate : " + date +
               "\nPayee : " + payee;
    }
}

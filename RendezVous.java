
package medical;

import personne.Patient;
import personne.Medecin;
import enums.StatutRendezVous;

public class RendezVous {
    private int idRendezVous;
    private String date;
    private String heure;
    private Patient patient;
    private Medecin medecin;
    private StatutRendezVous statut;

    public RendezVous() {
        idRendezVous = 0;
        date = "";
        heure = "";
        patient = new Patient();
        medecin = new Medecin();
        statut = StatutRendezVous.EN_ATTENTE;
    }

    public RendezVous(int idRendezVous, String date, String heure,
                      Patient patient, Medecin medecin,
                      StatutRendezVous statut) {
        this.idRendezVous = idRendezVous;
        this.date = date;
        this.heure = heure;
        this.patient = patient;
        this.medecin = medecin;
        this.statut = statut;
    }

    public int getIdRendezVous() {
        return idRendezVous;
    }

    public void setIdRendezVous(int idRendezVous) {
        this.idRendezVous = idRendezVous;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getHeure() {
        return heure;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public StatutRendezVous getStatut() {
        return statut;
    }

    public void setStatut(StatutRendezVous statut) {
        this.statut = statut;
    }

    public String toString() {
        return "Numero rendez-vous : " + idRendezVous +
               "\nDate : " + date +
               "\nHeure : " + heure +
               "\nPatient : " + patient.getNom() + " " + patient.getPrenom() +
               "\nMedecin : " + medecin.getNom() + " " + medecin.getPrenom() +
               "\nStatut : " + statut;
    }
}

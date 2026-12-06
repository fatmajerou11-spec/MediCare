
package medical;

import personne.Patient;
import personne.Medecin;

public class Consultation {
    private int idConsultation;
    private String date;
    private String diagnostic;
    private String observations;
    private Patient patient;
    private Medecin medecin;

    public Consultation() {
        idConsultation = 0;
        date = "";
        diagnostic = "";
        observations = "";
        patient = new Patient();
        medecin = new Medecin();
    }

    public Consultation(int idConsultation, String date,
                        String diagnostic, String observations,
                        Patient patient, Medecin medecin) {
        this.idConsultation = idConsultation;
        this.date = date;
        this.diagnostic = diagnostic;
        this.observations = observations;
        this.patient = patient;
        this.medecin = medecin;
    }

    public int getIdConsultation() {
        return idConsultation;
    }

    public void setIdConsultation(int idConsultation) {
        this.idConsultation = idConsultation;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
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

    public String toString() {
        return "Numero consultation : " + idConsultation +
               "\nDate : " + date +
               "\nDiagnostic : " + diagnostic +
               "\nObservations : " + observations +
               "\nPatient : " + patient.getNom() + " " + patient.getPrenom() +
               "\nMedecin : " + medecin.getNom() + " " + medecin.getPrenom();
    }
}

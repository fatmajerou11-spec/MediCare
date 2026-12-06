
package medical;

public class Prescription {
    private int idPrescription;
    private String nomMedicament;
    private String dosage;
    private String duree;
    private String instructions;

    public Prescription() {
        idPrescription = 0;
        nomMedicament = "";
        dosage = "";
        duree = "";
        instructions = "";
    }

    public Prescription(int idPrescription, String nomMedicament,
                        String dosage, String duree, String instructions) {
        this.idPrescription = idPrescription;
        this.nomMedicament = nomMedicament;
        this.dosage = dosage;
        this.duree = duree;
        this.instructions = instructions;
    }

    public int getIdPrescription() {
        return idPrescription;
    }

    public void setIdPrescription(int idPrescription) {
        this.idPrescription = idPrescription;
    }

    public String getNomMedicament() {
        return nomMedicament;
    }

    public void setNomMedicament(String nomMedicament) {
        this.nomMedicament = nomMedicament;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getDuree() {
        return duree;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String toString() {
        return "Numero prescription : " + idPrescription +
               "\nMedicament : " + nomMedicament +
               "\nDosage : " + dosage +
               "\nDuree : " + duree +
               "\nInstructions : " + instructions;
    }
}

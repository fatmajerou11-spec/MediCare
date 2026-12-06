
import java.util.ArrayList;
import java.util.Scanner;

import personne.*;
import gestion.*;
import medical.*;
import enums.*;
import interfaces.*;

public class MediCare {

    static Scanner sc = new Scanner(System.in);

    static GestionPatients gestionPatients = new GestionPatients();
    static GestionMedecins gestionMedecins = new GestionMedecins();
    static GestionRendezVous gestionRendezVous = new GestionRendezVous();

    static ArrayList<Consultation> consultations = new ArrayList<>();
    static ArrayList<Prescription> prescriptions = new ArrayList<>();
    static ArrayList<Facture> factures = new ArrayList<>();

    public static void main(String[] args) {

        int choix;

        do {
            System.out.println("\n===== MEDICARE =====");
            System.out.println("1. Administrateur");
            System.out.println("2. Secretaire");
            System.out.println("3. Medecin");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    menuAdministrateur();
                    break;

                case 2:
                    menuSecretaire();
                    break;

                case 3:
                    menuMedecin();
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    public static Adresse saisirAdresse() {
        System.out.print("Rue : ");
        String rue = sc.nextLine();

        System.out.print("Ville : ");
        String ville = sc.nextLine();

        System.out.print("Code postal : ");
        String codePostal = sc.nextLine();

        return new Adresse(rue, ville, codePostal);
    }

    public static Patient saisirPatient() {
        System.out.print("CIN : ");
        String cin = sc.nextLine();

        System.out.print("Nom : ");
        String nom = sc.nextLine();

        System.out.print("Prenom : ");
        String prenom = sc.nextLine();

        System.out.print("Telephone : ");
        String telephone = sc.nextLine();

        System.out.print("Date de naissance : ");
        String date = sc.nextLine();

        System.out.print("Groupe sanguin : ");
        String groupe = sc.nextLine();

        Adresse adresse = saisirAdresse();

        return new Patient(cin, nom, prenom, telephone,
                           adresse, date, groupe);
    }

    public static Medecin saisirMedecin() {
        System.out.print("CIN : ");
        String cin = sc.nextLine();

        System.out.print("Nom : ");
        String nom = sc.nextLine();

        System.out.print("Prenom : ");
        String prenom = sc.nextLine();

        System.out.print("Telephone : ");
        String telephone = sc.nextLine();

        System.out.println("Specialites :");
        Specialite[] specialites = Specialite.values();

        for (int i = 0; i < specialites.length; i++) {
            System.out.println((i + 1) + ". " + specialites[i]);
        }

        System.out.print("Votre choix : ");
        int choix = Integer.parseInt(sc.nextLine());

        Specialite specialite = specialites[choix - 1];

        System.out.print("Disponibilite : ");
        String disponibilite = sc.nextLine();

        Adresse adresse = saisirAdresse();

        return new Medecin(cin, nom, prenom, telephone,
                           adresse, specialite, disponibilite);
    }

    public static void menuAdministrateur() {
        int choix;

        do {
            System.out.println("\n===== MENU ADMINISTRATEUR =====");
            System.out.println("1. Ajouter medecin");
            System.out.println("2. Modifier medecin");
            System.out.println("3. Supprimer medecin");
            System.out.println("4. Afficher medecins");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    Medecin m = saisirMedecin();
                    gestionMedecins.ajouterMedecin(m);
                    break;

                case 2:
                    System.out.print("CIN du medecin : ");
                    String cin = sc.nextLine();

                    Medecin nouveau = saisirMedecin();
                    gestionMedecins.modifierMedecin(cin, nouveau);
                    break;

                case 3:
                    System.out.print("CIN du medecin : ");
                    cin = sc.nextLine();
                    gestionMedecins.supprimerMedecin(cin);
                    break;

                case 4:
                    gestionMedecins.afficherMedecins();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    public static void menuSecretaire() {
        int choix;

        do {
            System.out.println("\n===== MENU SECRETAIRE =====");
            System.out.println("1. Ajouter patient");
            System.out.println("2. Modifier patient");
            System.out.println("3. Supprimer patient");
            System.out.println("4. Chercher patient");
            System.out.println("5. Afficher patients");
            System.out.println("6. Ajouter rendez-vous");
            System.out.println("7. Afficher rendez-vous");
            System.out.println("8. Supprimer rendez-vous");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    Patient p = saisirPatient();
                    gestionPatients.ajouterPatient(p);
                    break;

                case 2:
                    System.out.print("CIN du patient : ");
                    String cin = sc.nextLine();

                    Patient nouveau = saisirPatient();
                    gestionPatients.modifierPatient(cin, nouveau);
                    break;

                case 3:
                    System.out.print("CIN du patient : ");
                    cin = sc.nextLine();
                    gestionPatients.supprimerPatient(cin);
                    break;

                case 4:
                    System.out.print("CIN du patient : ");
                    cin = sc.nextLine();

                    p = gestionPatients.chercherPatient(cin);

                    if (p != null) {
                        System.out.println(p);
                    } else {
                        System.out.println("Patient introuvable.");
                    }
                    break;

                case 5:
                    gestionPatients.afficherPatients();
                    break;

                case 6:
                    ajouterRendezVous();
                    break;

                case 7:
                    gestionRendezVous.afficherRendezVous();
                    break;

                case 8:
                    System.out.print("Numero du rendez-vous : ");
                    int id = Integer.parseInt(sc.nextLine());
                    gestionRendezVous.supprimerRendezVous(id);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    public static void ajouterRendezVous() {
        System.out.print("Numero rendez-vous : ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("CIN du patient : ");
        String cinPatient = sc.nextLine();

        Patient patient = gestionPatients.chercherPatient(cinPatient);

        if (patient == null) {
            System.out.println("Patient introuvable.");
            return;
        }

        System.out.print("CIN du medecin : ");
        String cinMedecin = sc.nextLine();

        Medecin medecin = gestionMedecins.chercherMedecin(cinMedecin);

        if (medecin == null) {
            System.out.println("Medecin introuvable.");
            return;
        }

        System.out.print("Date : ");
        String date = sc.nextLine();

        System.out.print("Heure : ");
        String heure = sc.nextLine();

        RendezVous r = new RendezVous(
            id, date, heure, patient, medecin,
            StatutRendezVous.EN_ATTENTE
        );

        gestionRendezVous.ajouterRendezVous(r);
    }

    public static void menuMedecin() {
        int choix;

        do {
            System.out.println("\n===== MENU MEDECIN =====");
            System.out.println("1. Afficher rendez-vous");
            System.out.println("2. Ajouter consultation");
            System.out.println("3. Afficher consultations");
            System.out.println("4. Ajouter prescription");
            System.out.println("5. Afficher prescriptions");
            System.out.println("6. Creer facture");
            System.out.println("7. Afficher factures");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {
                case 1:
                    gestionRendezVous.afficherRendezVous();
                    break;

                case 2:
                    ajouterConsultation();
                    break;

                case 3:
                    afficherConsultations();
                    break;

                case 4:
                    ajouterPrescription();
                    break;

                case 5:
                    afficherPrescriptions();
                    break;

                case 6:
                    ajouterFacture();
                    break;

                case 7:
                    afficherFactures();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    public static void ajouterConsultation() {
        System.out.print("Numero consultation : ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("CIN du patient : ");
        String cinPatient = sc.nextLine();

        Patient patient = gestionPatients.chercherPatient(cinPatient);

        if (patient == null) {
            System.out.println("Patient introuvable.");
            return;
        }

        System.out.print("CIN du medecin : ");
        String cinMedecin = sc.nextLine();

        Medecin medecin = gestionMedecins.chercherMedecin(cinMedecin);

        if (medecin == null) {
            System.out.println("Medecin introuvable.");
            return;
        }

        System.out.print("Date : ");
        String date = sc.nextLine();

        System.out.print("Diagnostic : ");
        String diagnostic = sc.nextLine();

        System.out.print("Observations : ");
        String observations = sc.nextLine();

        Consultation c = new Consultation(
            id, date, diagnostic, observations, patient, medecin
        );

        consultations.add(c);

        System.out.println("Consultation ajoutee avec succes.");
    }

    public static void afficherConsultations() {
        if (consultations.isEmpty()) {
            System.out.println("Aucune consultation.");
        } else {
            for (Consultation c : consultations) {
                System.out.println("--------------------");
                System.out.println(c);
            }
        }
    }

    public static void ajouterPrescription() {
        System.out.print("Numero prescription : ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Nom medicament : ");
        String nom = sc.nextLine();

        System.out.print("Dosage : ");
        String dosage = sc.nextLine();

        System.out.print("Duree : ");
        String duree = sc.nextLine();

        System.out.print("Instructions : ");
        String instructions = sc.nextLine();

        Prescription p = new Prescription(
            id, nom, dosage, duree, instructions
        );

        prescriptions.add(p);

        System.out.println("Prescription ajoutee avec succes.");
    }

    public static void afficherPrescriptions() {
        if (prescriptions.isEmpty()) {
            System.out.println("Aucune prescription.");
        } else {
            for (Prescription p : prescriptions) {
                System.out.println("--------------------");
                System.out.println(p);
            }
        }
    }

    public static void ajouterFacture() {
        System.out.print("Numero facture : ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("CIN du patient : ");
        String cin = sc.nextLine();

        Patient patient = gestionPatients.chercherPatient(cin);

        if (patient == null) {
            System.out.println("Patient introuvable.");
            return;
        }

        System.out.print("Montant en DT : ");
        double montant = Double.parseDouble(sc.nextLine());

        System.out.print("Date : ");
        String date = sc.nextLine();

        Facture f = new Facture(id, patient, montant, date, false);

        factures.add(f);
        f.afficherFacture();
    }

    public static void afficherFactures() {
        if (factures.isEmpty()) {
            System.out.println("Aucune facture.");
        } else {
            for (Facture f : factures) {
                System.out.println("--------------------");
                f.afficherFacture();
            }
        }
    }
}

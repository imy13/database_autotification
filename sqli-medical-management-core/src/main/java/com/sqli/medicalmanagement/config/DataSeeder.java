package com.sqli.medicalmanagement.config;

import com.sqli.medicalmanagement.domaine.entity.*;
import com.sqli.medicalmanagement.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final String DEFAULT_PASSWORD = "Mdps123";

    private final UserRepository userRepository;
    private final CollaborateurRepository collaborateurRepository;
    private final VisiteRepository visiteRepository;
    private final CreneauRepository creneauRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final AntecedentRepository antecedentRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final DemandeSpontaneeRepository demandeSpontaneeRepository;
    private final NotificationRepository notificationRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            log.info("Base de données déjà initialisée, skip du seeding.");
            return;
        }
        seedAll();
    }

    private void seedAll() {
        log.info("Initialisation des données de démonstration...");

        // --- Utilisateurs ---
        Admin admin = new Admin("admin@sqli.com", "Admin", "Principal", DEFAULT_PASSWORD);
        userRepository.save(admin);

        Rh rh = new Rh("salma.rh@sqli.com", "Salma", "El Ouardi", DEFAULT_PASSWORD);
        userRepository.save(rh);

        Medecin medecin = new Medecin("drlahlou@sqli.com", "Amine", "Lahlou", DEFAULT_PASSWORD);
        userRepository.save(medecin);

        // --- Collaborateurs ---
        Collaborateur c1 = new Collaborateur("ali.mahraoui@sqli.com", "Ali", "Mahraoui", DEFAULT_PASSWORD);
        c1.setPoste("Développeur Fullstack");
        c1.setVille("Casablanca");
        c1.setMatricule("SQ-2021-001");
        c1.setDepartement("Engineering");
        c1.setDateEntree(LocalDate.of(2021, 3, 15));
        c1.setTypeContrat("CDI");
        c1.setAptitude("Apte");
        c1.setDerniereVisiteDate(LocalDate.now().minusMonths(6));
        c1.setProchaineVisite(LocalDate.now().plusMonths(1));
        collaborateurRepository.save(c1);

        Collaborateur c2 = new Collaborateur("karim.tazi@sqli.com", "Karim", "Tazi", DEFAULT_PASSWORD);
        c2.setPoste("Architecte Cloud");
        c2.setVille("Rabat");
        c2.setMatricule("SQ-2020-042");
        c2.setDepartement("Infrastructure");
        c2.setDateEntree(LocalDate.of(2020, 9, 1));
        c2.setTypeContrat("CDI");
        c2.setAptitude("Apte");
        c2.setDerniereVisiteDate(LocalDate.now().minusMonths(2));
        c2.setProchaineVisite(LocalDate.now().plusDays(14));
        collaborateurRepository.save(c2);

        Collaborateur c3 = new Collaborateur("nadia.bennani@sqli.com", "Nadia", "Bennani", DEFAULT_PASSWORD);
        c3.setPoste("UX/UI Designer");
        c3.setVille("Casablanca");
        c3.setMatricule("SQ-2022-015");
        c3.setDepartement("Design");
        c3.setDateEntree(LocalDate.of(2022, 1, 10));
        c3.setTypeContrat("CDI");
        c3.setAptitude("À surveiller");
        c3.setDerniereVisiteDate(LocalDate.now().minusMonths(2));
        c3.setProchaineVisite(LocalDate.now().plusDays(7));
        collaborateurRepository.save(c3);

        Collaborateur c4 = new Collaborateur("sami.alami@sqli.com", "Sami", "Alami", DEFAULT_PASSWORD);
        c4.setPoste("Chef de projet");
        c4.setVille("Marrakech");
        c4.setMatricule("SQ-2019-008");
        c4.setDepartement("PMO");
        c4.setDateEntree(LocalDate.of(2019, 6, 20));
        c4.setTypeContrat("CDI");
        c4.setAptitude("Apte");
        c4.setDerniereVisiteDate(LocalDate.now().minusYears(1));
        c4.setProchaineVisite(LocalDate.now().plusDays(3));
        collaborateurRepository.save(c4);

        Collaborateur c5 = new Collaborateur("lila.mezouar@sqli.com", "Lila", "Mezouar", DEFAULT_PASSWORD);
        c5.setPoste("Ingénieure DevOps");
        c5.setVille("Casablanca");
        c5.setMatricule("SQ-2023-003");
        c5.setDepartement("Engineering");
        c5.setDateEntree(LocalDate.of(2023, 2, 1));
        c5.setTypeContrat("CDD");
        c5.setAptitude("Inapte");
        c5.setDerniereVisiteDate(LocalDate.now().minusDays(5));
        c5.setProchaineVisite(LocalDate.now().plusDays(30));
        collaborateurRepository.save(c5);

        // --- Créneaux (semaine courante + suivante) ---
        LocalDate today = LocalDate.now();
        LocalDate[] days = {
            today, today, today,
            today.plusDays(1), today.plusDays(1),
            today.plusDays(2), today.plusDays(2),
            today.plusDays(3), today.plusDays(3),
            today.plusDays(7), today.plusDays(7), today.plusDays(7)
        };
        LocalTime[] times = {
            LocalTime.of(9, 0), LocalTime.of(10, 0), LocalTime.of(11, 0),
            LocalTime.of(9, 0), LocalTime.of(10, 0),
            LocalTime.of(9, 30), LocalTime.of(14, 0),
            LocalTime.of(9, 0), LocalTime.of(11, 0),
            LocalTime.of(9, 0), LocalTime.of(10, 0), LocalTime.of(14, 30)
        };
        boolean[] availabilities = {
            false, false, true,
            true, true,
            true, true,
            true, true,
            true, true, true
        };

        Creneau[] creneaux = new Creneau[days.length];
        for (int i = 0; i < days.length; i++) {
            creneaux[i] = new Creneau(medecin, days[i], times[i], availabilities[i]);
            creneauRepository.save(creneaux[i]);
        }

        // --- Visites (passées + aujourd'hui) ---
        // Visite d'aujourd'hui pour c1 (terminée)
        Visite v1 = new Visite(c1, medecin, today, LocalTime.of(9, 0), "Terminée");
        v1.setObservations("Collaborateur en bonne santé générale. Légère tension artérielle surveillée. Apte au travail sans restriction.");
        visiteRepository.save(v1);

        // Prescription pour v1
        Prescription p1 = new Prescription(v1, "Lisinopril 5mg", "1 comprimé par jour le matin", "3 mois");
        prescriptionRepository.save(p1);

        // Visite d'aujourd'hui pour c2 (en cours)
        Visite v2 = new Visite(c2, medecin, today, LocalTime.of(10, 0), "En cours");
        visiteRepository.save(v2);

        // Visite d'aujourd'hui pour c3 (planifiée)
        Visite v3 = new Visite(c3, medecin, today.plusDays(1), LocalTime.of(9, 0), "Planifiée");
        visiteRepository.save(v3);

        // Visite passée c4
        Visite v4 = new Visite(c4, medecin, today.minusMonths(10), LocalTime.of(11, 0), "Terminée");
        v4.setObservations("Bilan complet satisfaisant. Recommandation : activité physique modérée.");
        visiteRepository.save(v4);

        // Visite passée c5
        Visite v5 = new Visite(c5, medecin, today.minusDays(5), LocalTime.of(14, 0), "Terminée");
        v5.setObservations("Douleurs lombaires chroniques. Prescription d'arrêt de travail 15 jours. Inapte temporaire.");
        visiteRepository.save(v5);

        Prescription p2 = new Prescription(v5, "Ibuprofène 400mg", "1 comprimé 3 fois par jour après les repas", "10 jours");
        prescriptionRepository.save(p2);
        Prescription p3 = new Prescription(v5, "Myolastan 50mg", "1 comprimé le soir", "7 jours");
        prescriptionRepository.save(p3);

        // Visite future c4
        Visite v6 = new Visite(c4, medecin, today.plusDays(3), LocalTime.of(9, 0), "Planifiée");
        visiteRepository.save(v6);

        // Marquer créneaux de v1 et v2 comme indisponibles (déjà fait dans disponibilités)

        // --- Dossiers médicaux ---
        DossierMedical d1 = new DossierMedical(c1);
        dossierMedicalRepository.save(d1);
        antecedentRepository.save(new Antecedent(d1, "Allergie", "Allergie à la pénicilline", LocalDate.of(2015, 3, 1)));
        antecedentRepository.save(new Antecedent(d1, "Chirurgie", "Appendicectomie", LocalDate.of(2018, 7, 12)));

        DossierMedical d2 = new DossierMedical(c2);
        dossierMedicalRepository.save(d2);
        antecedentRepository.save(new Antecedent(d2, "Maladie chronique", "Hypertension artérielle légère, traitée", LocalDate.of(2020, 1, 15)));

        DossierMedical d3 = new DossierMedical(c3);
        dossierMedicalRepository.save(d3);
        antecedentRepository.save(new Antecedent(d3, "Allergie", "Rhinite allergique saisonnière", LocalDate.of(2019, 5, 20)));
        antecedentRepository.save(new Antecedent(d3, "Maladie chronique", "Troubles anxieux modérés, suivi psychologique en cours", LocalDate.of(2022, 3, 8)));

        DossierMedical d4 = new DossierMedical(c4);
        dossierMedicalRepository.save(d4);

        DossierMedical d5 = new DossierMedical(c5);
        dossierMedicalRepository.save(d5);
        antecedentRepository.save(new Antecedent(d5, "Maladie chronique", "Lombalgie chronique, antécédents de hernie discale L4-L5", LocalDate.of(2021, 11, 5)));

        // --- Demandes spontanées ---
        DemandeSpontanee dem1 = new DemandeSpontanee(c3, "Symptômes persistants",
            "Maux de tête persistants depuis 3 jours, difficultés de concentration.", LocalDate.now().minusDays(1), "En attente");
        demandeSpontaneeRepository.save(dem1);

        DemandeSpontanee dem2 = new DemandeSpontanee(c5, "Reprise après maladie",
            "Retour après arrêt de travail pour lombalgie. Demande de visite de reprise.", LocalDate.now().minusDays(6), "Acceptée");
        demandeSpontaneeRepository.save(dem2);

        // --- Notifications ---
        notificationRepository.save(new Notification(c1, "convocation_sent", "Visite annuelle planifiée",
            "Votre visite annuelle est planifiée pour aujourd'hui à 09h00.", LocalDateTime.now().minusHours(2), false));
        notificationRepository.save(new Notification(c2, "convocation_sent", "Visite de reprise planifiée",
            "Votre visite de reprise est planifiée pour aujourd'hui à 10h00.", LocalDateTime.now().minusHours(1), true));
        notificationRepository.save(new Notification(c3, "convocation_sent", "Visite périodique planifiée",
            "Votre visite périodique est planifiée pour demain à 09h00.", LocalDateTime.now().minusMinutes(30), true));
        notificationRepository.save(new Notification(rh, "info", "Demande spontanée reçue",
            "Nadia Bennani a soumis une demande de visite spontanée.", LocalDateTime.now().minusDays(1), true));
        notificationRepository.save(new Notification(rh, "info", "Visite terminée",
            "La visite annuelle d'Ali Mahraoui s'est terminée avec succès.", LocalDateTime.now().minusMinutes(15), true));

        log.info("Données de démonstration créées avec succès !");
    }
}


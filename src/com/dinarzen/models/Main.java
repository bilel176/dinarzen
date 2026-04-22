package com.dinarzen.models;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Point d'entrée DinarZen — Sprint 2 — Groupe de 4
 *
 * Compilation :
 *   javac -encoding UTF-8 -d out src/com/dinarzen/models/*.java
 * Exécution :
 *   java -cp out com.dinarzen.models.Main
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║    DinarZen — Démonstration Finale V2    ║");
        System.out.println("║  Gestion de Budget Étudiant — FSEGT UTM  ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        // ══════════════════════════════════════════
        // SCÉNARIO 1 — Inscription & Connexion
        // Responsable : Louati Aziz (PO)
        // ══════════════════════════════════════════
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  📌 Scénario 1 : Inscription & Connexion");
        System.out.println("  🔐 Responsable : Louati Aziz (PO)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Etudiant ahmed = new Etudiant(1, "Ahmed Benali", "ahmed@etudiant.utm.tn", "pass1234", 500.0);
        ahmed.sInscrire();

        // Test email invalide
        Etudiant invalide = new Etudiant(0, "Test", "emailinvalide", "pass1234", 300.0);
        invalide.sInscrire();

        // Connexion réussie
        ahmed.seConnecter("ahmed@etudiant.utm.tn", "pass1234");

        // Mauvais mot de passe
        ahmed.seConnecter("ahmed@etudiant.utm.tn", "mauvais");

        // Autres étudiants
        Etudiant fatma = new Etudiant(2, "Fatma Trabelsi", "fatma@etudiant.utm.tn", "pass5678", 450.0);
        fatma.sInscrire();
        Etudiant khalil = new Etudiant(3, "Khalil Mansour", "khalil@etudiant.utm.tn", "pass9999", 600.0);
        khalil.sInscrire();
        System.out.println();

        // ══════════════════════════════════════════
        // SCÉNARIO 2 — Dépenses & Revenus
        // Responsable : Yahyaoui Mohamed Bilel (SM)
        // ══════════════════════════════════════════
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  📌 Scénario 2 : Dépenses & Revenus");
        System.out.println("  📥 Responsable : Yahyaoui Mohamed Bilel (SM)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Revenu bourse = new Revenu(1, 500.0, new Date(), "Bourse MESRS Avril", "Bourse");
        ahmed.ajouterRevenu(bourse);

        Revenu job = new Revenu(2, 200.0, new Date(), "Job étudiant", "Travail");
        ahmed.ajouterRevenu(job);

        Depense sandwich = new Depense(1, 12.0, new Date(), "Sandwich + Jus", "Nourriture");
        ahmed.ajouterDepense(sandwich);

        Depense metro = new Depense(2, 3.0, new Date(), "Metro Tunis", "Transport");
        ahmed.ajouterDepense(metro);

        Depense livre = new Depense(3, 35.0, new Date(), "Livre Java", "Cours");
        ahmed.ajouterDepense(livre);

        Depense cinema = new Depense(4, 18.0, new Date(), "Cinéma Pathé", "Loisirs");
        ahmed.ajouterDepense(cinema);

        // Test solde insuffisant
        System.out.println("--- Test solde insuffisant ---");
        Depense tropChere = new Depense(5, 9999.0, new Date(), "Achat impossible", "Autre");
        ahmed.ajouterDepense(tropChere);
        System.out.println();

        // ══════════════════════════════════════════
        // SCÉNARIO 3 — Tableau de bord & Stats
        // Responsable : Louati Aziz (PO)
        // ══════════════════════════════════════════
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  📌 Scénario 3 : Tableau de bord & Stats");
        System.out.println("  📊 Responsable : Louati Aziz (PO)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        TableauDeBord tableau = new TableauDeBord(ahmed);
        tableau.afficherResume();
        System.out.println();
        tableau.afficherStatistiquesMensuelles();
        System.out.println();

        // ══════════════════════════════════════════
        // SCÉNARIO 4 — Objectifs d'épargne
        // Responsable : Bachhamba Seifedine
        // ══════════════════════════════════════════
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  📌 Scénario 4 : Objectifs d'épargne");
        System.out.println("  🎯 Responsable : Bachhamba Seifedine");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Date limite dans 20 jours → alerte
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 20);
        Date dateProche = cal.getTime();

        // Date limite dans 3 mois → pas d'alerte
        Calendar cal2 = Calendar.getInstance();
        cal2.add(Calendar.MONTH, 3);
        Date dateLoin = cal2.getTime();

        ObjectifEpargne telephone = new ObjectifEpargne(1, "Nouveau téléphone", 1200.0, dateProche, ahmed);
        ahmed.ajouterObjectif(telephone);
        telephone.ajouterContribution(200.0);
        telephone.ajouterContribution(300.0);
        telephone.afficherDetails();
        telephone.verifierAlerte();
        System.out.println();

        ObjectifEpargne voyage = new ObjectifEpargne(2, "Voyage Hammamet", 800.0, dateLoin, ahmed);
        ahmed.ajouterObjectif(voyage);
        voyage.ajouterContribution(100.0);
        voyage.afficherDetails();
        voyage.verifierAlerte();
        System.out.println();

        // Test suppression
        ObjectifEpargne aSupprimer = new ObjectifEpargne(3, "Objectif annulé", 500.0, dateLoin, ahmed);
        ahmed.ajouterObjectif(aSupprimer);
        aSupprimer.ajouterContribution(50.0);
        aSupprimer.supprimerObjectif();
        System.out.println();

        // ══════════════════════════════════════════
        // SCÉNARIO 5 — Administration
        // Responsable : Zaghdoud Anas
        // ══════════════════════════════════════════
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  📌 Scénario 5 : Administration");
        System.out.println("  👨‍💼 Responsable : Zaghdoud Anas");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        List<Etudiant> tous = new ArrayList<>();
        tous.add(ahmed); tous.add(fatma); tous.add(khalil);

        Administrateur admin = new Administrateur(99, "Zaghdoud Anas", "admin@dinarzen.tn", "admin123", tous);
        admin.afficherUtilisateurs();
        System.out.println();

        admin.rechercherParEmail("fatma@etudiant.utm.tn");
        admin.rechercherParEmail("inconnu@mail.com");
        System.out.println();

        admin.desactiverCompte(khalil);
        khalil.seConnecter("khalil@etudiant.utm.tn", "pass9999");
        admin.reactiverCompte(khalil);
        khalil.seConnecter("khalil@etudiant.utm.tn", "pass9999");
        System.out.println();

        admin.consulterStatistiquesGlobales();

        // ══════════════════════════════════════════
        // FIN
        // ══════════════════════════════════════════
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   ✅ Sprint 2 — Démonstration Complète ! ║");
        System.out.println("║                                          ║");
        System.out.println("║  Louati Aziz  |  Yahyaoui Mohamed Bilel  ║");
        System.out.println("║  Bachhamba Seifedine  |  Zaghdoud Anas   ║");
        System.out.println("║  FSEGT — Université Tunis El Manar 2026  ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}

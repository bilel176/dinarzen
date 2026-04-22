package com.dinarzen.models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Représente le tableau de bord d'un étudiant.
 * Responsable : Louati Aziz (Product Owner)
 * Fonctionnalité : Tableau de bord & Statistiques
 *
 * Prompt IA utilisé :
 * "Génère une méthode Java qui groupe des dépenses par catégorie
 *  et affiche le pourcentage de chacune avec une barre ASCII."
 * Corrections apportées :
 * - Utilisation de LocalDate.now() au lieu de date codée en dur
 * - Méthode afficherBarre() séparée pour lisibilité
 * - Alerte budget intégrée directement dans afficherResume()
 */
public class TableauDeBord {

    private double soldeActuel;
    private String moisCourant;
    private Etudiant etudiant;

    public TableauDeBord() {
        this.moisCourant = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/yyyy"));
    }

    public TableauDeBord(Etudiant etudiant) {
        this.etudiant = etudiant;
        this.soldeActuel = etudiant.getSolde();
        this.moisCourant = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/yyyy"));
    }

    public double calculerSolde() {
        double total = etudiant.getBudgetMensuel();
        for (Revenu r : etudiant.getRevenus()) total += r.getMontant();
        for (Depense d : etudiant.getDepenses()) total -= d.getMontant();
        this.soldeActuel = total;
        return soldeActuel;
    }

    public void afficherResume() {
        double totalDepenses = 0, totalRevenus = 0;
        for (Depense d : etudiant.getDepenses()) totalDepenses += d.getMontant();
        for (Revenu r : etudiant.getRevenus()) totalRevenus += r.getMontant();

        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  📊 Tableau de bord — " + moisCourant + "              │");
        System.out.println("│  👤 " + etudiant.getNom());
        System.out.println("├─────────────────────────────────────────┤");
        System.out.printf( "│  💰 Solde actuel    : %8.1f DT       │%n", calculerSolde());
        System.out.printf( "│  📈 Total revenus   : %8.1f DT       │%n", totalRevenus);
        System.out.printf( "│  📉 Total dépenses  : %8.1f DT       │%n", totalDepenses);
        System.out.printf( "│  🏦 Budget mensuel  : %8.1f DT       │%n", etudiant.getBudgetMensuel());
        System.out.println("└─────────────────────────────────────────┘");
        verifierAlerteBudget(totalDepenses);
    }

    public void verifierAlerteBudget(double totalDepenses) {
        double ratio = totalDepenses / etudiant.getBudgetMensuel();
        if (ratio >= 1.0) System.out.println("🚨 ALERTE CRITIQUE : Budget mensuel DÉPASSÉ !");
        else if (ratio >= 0.80) System.out.printf("⚠️  ALERTE : %.0f%% du budget mensuel consommé !%n", ratio * 100);
        else System.out.printf("✅ Budget OK : %.0f%% consommé%n", ratio * 100);
    }

    public void afficherStatistiquesMensuelles() {
        double nourriture = 0, transport = 0, cours = 0, loisirs = 0, autre = 0;
        for (Depense d : etudiant.getDepenses()) {
            switch (d.getCategorie()) {
                case "Nourriture": nourriture += d.getMontant(); break;
                case "Transport":  transport  += d.getMontant(); break;
                case "Cours":      cours      += d.getMontant(); break;
                case "Loisirs":    loisirs    += d.getMontant(); break;
                default:           autre      += d.getMontant(); break;
            }
        }
        double total = nourriture + transport + cours + loisirs + autre;
        System.out.println("📈 Statistiques — " + moisCourant + " :");
        if (total == 0) { System.out.println("  Aucune dépense ce mois."); return; }
        afficherBarre("🍕 Nourriture", nourriture, total);
        afficherBarre("🚌 Transport ", transport,  total);
        afficherBarre("📚 Cours     ", cours,      total);
        afficherBarre("🎮 Loisirs   ", loisirs,    total);
        if (autre > 0) afficherBarre("📦 Autre     ", autre, total);
        System.out.printf("  ─────────────────── Total : %.1f DT%n", total);
    }

    private void afficherBarre(String label, double montant, double total) {
        if (montant == 0) return;
        int pct = (int) ((montant / total) * 100);
        String barre = "█".repeat(pct / 5) + "░".repeat(20 - pct / 5);
        System.out.printf("  %s : %s %3d%% (%.1f DT)%n", label, barre, pct, montant);
    }

    public void genererRapportMensuel() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║    RAPPORT MENSUEL — " + moisCourant + "              ║");
        System.out.println("╚══════════════════════════════════════════╝");
        afficherResume();
        System.out.println();
        afficherStatistiquesMensuelles();
    }

    public double getSoldeActuel() { return soldeActuel; }
    public void setSoldeActuel(double s) { this.soldeActuel = s; }
    public String getMoisCourant() { return moisCourant; }
    public void setMoisCourant(String m) { this.moisCourant = m; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant e) { this.etudiant = e; }

    @Override
    public String toString() {
        return "TableauDeBord{etudiant='" + etudiant.getNom() + "', solde=" + soldeActuel + " DT}";
    }
}

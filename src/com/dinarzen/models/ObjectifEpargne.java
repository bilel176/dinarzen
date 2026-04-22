package com.dinarzen.models;

import java.util.Date;

/**
 * Représente un objectif d'épargne d'un étudiant.
 * Responsable : Bachhamba Seifedine
 * Fonctionnalité : Gestion des objectifs d'épargne
 *
 * Prompt IA utilisé :
 * "Génère ajouterContribution() qui déduit du solde réel de l'étudiant
 *  et calculerJoursRestants() avec Date en Java."
 * Corrections apportées :
 * - Vérification solde suffisant avant contribution
 * - Retour -1 si dateLimite null
 * - Intégration avec verifierAlerte() pour < 30 jours
 */
public class ObjectifEpargne {

    private int id;
    private String nom;
    private double montantCible;
    private double montantActuel;
    private Date dateLimite;
    private boolean estAtteint;
    private Etudiant etudiant;

    public ObjectifEpargne() {
        this.montantActuel = 0;
        this.estAtteint = false;
    }

    public ObjectifEpargne(int id, String nom, double montantCible, Date dateLimite, Etudiant etudiant) {
        this.id = id;
        this.nom = nom;
        this.montantCible = montantCible;
        this.montantActuel = 0;
        this.dateLimite = dateLimite;
        this.estAtteint = false;
        this.etudiant = etudiant;
    }

    public boolean ajouterContribution(double montant) {
        if (montant <= 0) { System.out.println("❌ Montant invalide."); return false; }
        if (estAtteint) { System.out.println("ℹ️  Objectif déjà atteint !"); return false; }
        if (etudiant != null && montant > etudiant.getSolde()) {
            System.out.println("❌ Solde insuffisant. (Solde : " + etudiant.getSolde() + " DT)");
            return false;
        }
        this.montantActuel += montant;
        if (etudiant != null) etudiant.mettreAJourSolde(-montant);
        System.out.printf("💰 Contribution : +%.1f DT → %.1f / %.1f DT (%.0f%%)%n",
            montant, montantActuel, montantCible, calculerProgression());
        if (this.montantActuel >= this.montantCible) {
            this.estAtteint = true;
            System.out.println("🎉 Félicitations ! Objectif '" + nom + "' atteint !");
        }
        return true;
    }

    public double calculerProgression() {
        if (montantCible == 0) return 0;
        return Math.min((montantActuel / montantCible) * 100, 100);
    }

    public long calculerJoursRestants() {
        if (dateLimite == null) return -1;
        long diff = dateLimite.getTime() - new Date().getTime();
        return diff / (1000L * 60 * 60 * 24);
    }

    public boolean verifierAlerte() {
        if (estAtteint) return false;
        long jours = calculerJoursRestants();
        if (jours < 0) {
            System.out.println("🚨 ALERTE : Objectif '" + nom + "' — Date limite dépassée !");
            return true;
        }
        if (jours <= 30) {
            System.out.println("⚠️  ALERTE : '" + nom + "' — " + jours
                + " jours restants ! (Manque : " + (montantCible - montantActuel) + " DT)");
            return true;
        }
        return false;
    }

    public boolean supprimerObjectif() {
        if (estAtteint) { System.out.println("❌ Impossible de supprimer un objectif atteint."); return false; }
        if (etudiant != null && montantActuel > 0) {
            etudiant.mettreAJourSolde(montantActuel);
            System.out.println("💰 " + montantActuel + " DT remboursés.");
        }
        System.out.println("🗑️  Objectif '" + nom + "' supprimé.");
        return true;
    }

    public void afficherDetails() {
        int pct = (int) calculerProgression();
        String barre = "█".repeat(pct / 5) + "░".repeat(20 - pct / 5);
        System.out.printf("🎯 %-20s : %s %3d%%%n", nom, barre, pct);
        System.out.printf("   %.1f / %.1f DT | %s%n", montantActuel, montantCible,
            estAtteint ? "✅ Atteint !" : "⏳ " + calculerJoursRestants() + " jours restants");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public double getMontantCible() { return montantCible; }
    public void setMontantCible(double m) { this.montantCible = m; }
    public double getMontantActuel() { return montantActuel; }
    public void setMontantActuel(double m) { this.montantActuel = m; }
    public Date getDateLimite() { return dateLimite; }
    public void setDateLimite(Date d) { this.dateLimite = d; }
    public boolean isEstAtteint() { return estAtteint; }
    public void setEstAtteint(boolean e) { this.estAtteint = e; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant e) { this.etudiant = e; }

    @Override
    public String toString() {
        return "ObjectifEpargne{nom='" + nom + "', " + String.format("%.0f", calculerProgression()) + "%}";
    }
}

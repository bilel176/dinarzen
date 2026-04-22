package com.dinarzen.models;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Représente un étudiant utilisateur de DinarZen.
 * Responsable : Louati Aziz (Product Owner)
 * Fonctionnalité : Authentification + Tableau de bord
 *
 * Prompt IA utilisé :
 * "Génère une méthode Java validerEmail() avec regex et
 *  verifierAlerteBudget() avec seuil configurable."
 * Corrections apportées :
 * - Ajout ^ et $ pour validation stricte
 * - Seuil configurable via constante SEUIL_ALERTE
 * - Messages d'erreur en français
 */
public class Etudiant extends Utilisateur {

    private double solde;
    private double budgetMensuel;
    private boolean compteActif;
    private List<Depense> depenses;
    private List<Revenu> revenus;
    private List<ObjectifEpargne> objectifs;

    private static final double SEUIL_ALERTE = 0.80;

    public Etudiant() {
        super();
        this.depenses = new ArrayList<>();
        this.revenus = new ArrayList<>();
        this.objectifs = new ArrayList<>();
        this.compteActif = true;
    }

    public Etudiant(int id, String nom, String email, String motDePasse, double budgetMensuel) {
        super(id, nom, email, motDePasse);
        this.budgetMensuel = budgetMensuel;
        this.solde = budgetMensuel;
        this.compteActif = true;
        this.depenses = new ArrayList<>();
        this.revenus = new ArrayList<>();
        this.objectifs = new ArrayList<>();
    }

    /**
     * Valide le format email avec expression régulière.
     * Prompt IA : "Génère validerEmail() avec regex en Java"
     * Correction : ajout ^$ + message français
     */
    public boolean validerEmail(String email) {
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        boolean valide = Pattern.matches(regex, email);
        if (!valide) System.out.println("❌ Email invalide : " + email);
        return valide;
    }

    public boolean sInscrire() {
        if (getNom() == null || getNom().trim().isEmpty()) {
            System.out.println("❌ Nom obligatoire."); return false;
        }
        if (!validerEmail(getEmail())) {
            System.out.println("❌ Inscription échouée."); return false;
        }
        if (getMotDePasse() == null || getMotDePasse().length() < 8) {
            System.out.println("❌ Mot de passe < 8 caractères."); return false;
        }
        if (budgetMensuel <= 0) {
            System.out.println("❌ Budget mensuel invalide."); return false;
        }
        System.out.println("✅ Compte créé : " + getNom()
            + " (" + getEmail() + ") | Budget : " + budgetMensuel + " DT");
        return true;
    }

    @Override
    public boolean seConnecter(String email, String motDePasse) {
        if (!compteActif) {
            System.out.println("❌ Compte désactivé. Contactez l'administrateur."); return false;
        }
        if (!getEmail().equals(email) || !getMotDePasse().equals(motDePasse)) {
            System.out.println("❌ Email ou mot de passe incorrect."); return false;
        }
        System.out.println("✅ Connexion réussie — Bienvenue " + getNom() + " !");
        return true;
    }

    public void mettreAJourSolde(double montant) {
        this.solde += montant;
    }

    /**
     * Vérifie si le budget est dépassé et déclenche une alerte.
     * Prompt IA : "Génère une méthode qui compare dépenses au budget
     *  et affiche une alerte si le seuil est dépassé"
     * Correction : seuil 80% configurable + message français
     */
    public void verifierAlerteBudget() {
        double totalDepenses = 0;
        for (Depense d : depenses) totalDepenses += d.getMontant();
        double ratio = totalDepenses / budgetMensuel;
        if (ratio >= 1.0) {
            System.out.println("🚨 ALERTE : Budget DÉPASSÉ ! ("
                + totalDepenses + " / " + budgetMensuel + " DT)");
        } else if (ratio >= SEUIL_ALERTE) {
            System.out.printf("⚠️  ALERTE : %.0f%% du budget consommé ! (%.1f / %.1f DT)%n",
                ratio * 100, totalDepenses, budgetMensuel);
        }
    }

    public boolean ajouterDepense(Depense depense) {
        if (depense.getMontant() <= 0) {
            System.out.println("❌ Montant invalide."); return false;
        }
        if (depense.getMontant() > this.solde) {
            System.out.println("❌ Solde insuffisant — Dépense refusée."
                + " (Solde : " + solde + " DT | Demandé : " + depense.getMontant() + " DT)");
            return false;
        }
        this.depenses.add(depense);
        mettreAJourSolde(-depense.getMontant());
        System.out.println("📉 Dépense ajoutée : " + depense.getDescription()
            + " | -" + depense.getMontant() + " DT | Solde : " + this.solde + " DT");
        verifierAlerteBudget();
        return true;
    }

    public void ajouterRevenu(Revenu revenu) {
        if (revenu.getMontant() <= 0) {
            System.out.println("❌ Montant revenu invalide."); return;
        }
        this.revenus.add(revenu);
        mettreAJourSolde(revenu.getMontant());
        System.out.println("📈 Revenu ajouté : " + revenu.getDescription()
            + " | +" + revenu.getMontant() + " DT | Solde : " + this.solde + " DT");
    }

    public void ajouterObjectif(ObjectifEpargne objectif) {
        this.objectifs.add(objectif);
        System.out.println("🎯 Objectif créé : " + objectif.getNom()
            + " | Cible : " + objectif.getMontantCible() + " DT");
    }

    public void afficherSolde() {
        System.out.println("💳 Solde de " + getNom() + " : " + this.solde + " DT");
    }

    @Override
    public void afficherDetails() {
        System.out.println("👤 " + getNom() + " | " + getEmail()
            + " | Solde : " + solde + " DT | Budget : " + budgetMensuel + " DT"
            + " | " + (compteActif ? "✅ Actif" : "🔴 Désactivé"));
    }

    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }
    public double getBudgetMensuel() { return budgetMensuel; }
    public void setBudgetMensuel(double b) { this.budgetMensuel = b; }
    public boolean isCompteActif() { return compteActif; }
    public void setCompteActif(boolean a) { this.compteActif = a; }
    public List<Depense> getDepenses() { return depenses; }
    public List<Revenu> getRevenus() { return revenus; }
    public List<ObjectifEpargne> getObjectifs() { return objectifs; }

    @Override
    public String toString() {
        return "Etudiant{nom='" + getNom() + "', solde=" + solde + " DT}";
    }
}

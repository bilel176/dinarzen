package com.dinarzen.models;

import java.util.List;

/**
 * Représente l'administrateur de DinarZen.
 * Responsable : Zaghdoud Anas
 * Fonctionnalité : Tableau de bord Administrateur
 *
 * Prompt IA utilisé :
 * "Génère rechercherParEmail() qui parcourt une liste et retourne
 *  l'objet dont l'email correspond, null sinon. Et
 *  consulterStatistiquesGlobales() qui agrège les données."
 * Corrections apportées :
 * - equalsIgnoreCase() pour recherche insensible à la casse
 * - Message d'erreur si non trouvé + affichage solde
 * - Agrégation complète (dépenses, revenus, objectifs atteints)
 */
public class Administrateur extends Utilisateur {

    private String niveauAcces;
    private List<Etudiant> listeEtudiants;

    public Administrateur() { super(); this.niveauAcces = "ADMIN"; }

    public Administrateur(int id, String nom, String email, String motDePasse, List<Etudiant> listeEtudiants) {
        super(id, nom, email, motDePasse);
        this.niveauAcces = "ADMIN";
        this.listeEtudiants = listeEtudiants;
    }

    public void afficherUtilisateurs() {
        System.out.println("👥 Liste des étudiants (" + listeEtudiants.size() + ") :");
        System.out.println("  ─────────────────────────────────────────────────────");
        for (Etudiant e : listeEtudiants) {
            System.out.printf("  %-22s | %-32s | %s%n",
                e.getNom(), e.getEmail(),
                e.isCompteActif() ? "✅ Actif" : "🔴 Désactivé");
        }
        System.out.println("  ─────────────────────────────────────────────────────");
    }

    public Etudiant rechercherParEmail(String email) {
        for (Etudiant e : listeEtudiants) {
            if (e.getEmail().equalsIgnoreCase(email)) {
                System.out.println("✅ Trouvé : " + e.getNom() + " | Solde : " + e.getSolde() + " DT");
                return e;
            }
        }
        System.out.println("❌ Aucun étudiant avec l'email : " + email);
        return null;
    }

    public void desactiverCompte(Etudiant etudiant) {
        if (!etudiant.isCompteActif()) { System.out.println("ℹ️  Déjà désactivé."); return; }
        etudiant.setCompteActif(false);
        System.out.println("🔴 Compte désactivé : " + etudiant.getNom());
    }

    public void reactiverCompte(Etudiant etudiant) {
        if (etudiant.isCompteActif()) { System.out.println("ℹ️  Déjà actif."); return; }
        etudiant.setCompteActif(true);
        System.out.println("✅ Compte réactivé : " + etudiant.getNom());
    }

    public void consulterStatistiquesGlobales() {
        int nbActifs = 0, nbDesact = 0, nbTx = 0, nbObj = 0, nbObjAtteints = 0;
        double totalDep = 0, totalRev = 0;
        for (Etudiant e : listeEtudiants) {
            if (e.isCompteActif()) nbActifs++; else nbDesact++;
            nbTx += e.getDepenses().size() + e.getRevenus().size();
            for (Depense d : e.getDepenses()) totalDep += d.getMontant();
            for (Revenu r : e.getRevenus()) totalRev += r.getMontant();
            nbObj += e.getObjectifs().size();
            for (ObjectifEpargne o : e.getObjectifs()) if (o.isEstAtteint()) nbObjAtteints++;
        }
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   📊 Statistiques Globales — DinarZen   ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  👥 Total étudiants    : " + listeEtudiants.size());
        System.out.println("║  ✅ Comptes actifs     : " + nbActifs);
        System.out.println("║  🔴 Comptes désact.    : " + nbDesact);
        System.out.println("║  💳 Transactions       : " + nbTx);
        System.out.printf( "║  📉 Total dépenses     : %.1f DT%n", totalDep);
        System.out.printf( "║  📈 Total revenus      : %.1f DT%n", totalRev);
        System.out.println("║  🎯 Objectifs créés    : " + nbObj);
        System.out.println("║  🏆 Objectifs atteints : " + nbObjAtteints);
        System.out.println("╚══════════════════════════════════════════╝");
    }

    @Override
    public void afficherDetails() {
        System.out.println("👨‍💼 Admin : " + getNom() + " | " + getEmail() + " | " + niveauAcces);
    }

    public String getNiveauAcces() { return niveauAcces; }
    public void setNiveauAcces(String n) { this.niveauAcces = n; }
    public List<Etudiant> getListeEtudiants() { return listeEtudiants; }
    public void setListeEtudiants(List<Etudiant> l) { this.listeEtudiants = l; }

    @Override
    public String toString() {
        return "Administrateur{nom='" + getNom() + "', acces='" + niveauAcces + "'}";
    }
}

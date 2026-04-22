package com.dinarzen.models;

import java.util.Date;

/**
 * Représente une dépense effectuée par un étudiant.
 * Responsable : Yahyaoui Mohamed Bilel
 * Fonctionnalité : Ajout de dépenses & revenus
 */
public class Depense extends Transaction {

    // ===== CHAMPS PRIVÉS =====
    private String categorie;

    // ===== CONSTRUCTEUR VIDE =====
    public Depense() {
        super();
    }

    // ===== CONSTRUCTEUR COMPLET =====
    public Depense(int id, double montant, Date date, String description, String categorie) {
        super(id, montant, date, description);
        this.categorie = categorie;
    }

    // ===== MÉTHODES MÉTIER =====

    /**
     * Enregistre la dépense dans le système.
     */
    public void ajouterDepense() {
        if (getMontant() <= 0) {
            System.out.println("❌ Montant invalide : doit être supérieur à 0.");
            return;
        }
        System.out.println("📉 Dépense ajoutée : "
            + getDescription()
            + " | Catégorie : " + categorie
            + " | Montant : -" + getMontant() + " DT");
    }

    @Override
    public void afficherDetails() {
        System.out.println("📉 Dépense #" + getId()
            + " | " + getDescription()
            + " | Catégorie : " + categorie
            + " | -" + getMontant() + " DT"
            + " | " + getDate());
    }

    // ===== GETTERS / SETTERS =====
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    @Override
    public String toString() {
        return "Depense{description='" + getDescription()
            + "', categorie='" + categorie
            + "', montant=-" + getMontant() + " DT}";
    }
}

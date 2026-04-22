package com.dinarzen.models;

import java.util.Date;

/**
 * Représente un revenu perçu par un étudiant.
 * Responsable : Yahyaoui Mohamed Bilel
 * Fonctionnalité : Ajout de dépenses & revenus
 */
public class Revenu extends Transaction {

    // ===== CHAMPS PRIVÉS =====
    private String source;

    // ===== CONSTRUCTEUR VIDE =====
    public Revenu() {
        super();
    }

    // ===== CONSTRUCTEUR COMPLET =====
    public Revenu(int id, double montant, Date date, String description, String source) {
        super(id, montant, date, description);
        this.source = source;
    }

    // ===== MÉTHODES MÉTIER =====

    /**
     * Enregistre le revenu dans le système.
     */
    public void ajouterRevenu() {
        if (getMontant() <= 0) {
            System.out.println("❌ Montant invalide : doit être supérieur à 0.");
            return;
        }
        System.out.println("📈 Revenu ajouté : "
            + getDescription()
            + " | Source : " + source
            + " | Montant : +" + getMontant() + " DT");
    }

    @Override
    public void afficherDetails() {
        System.out.println("📈 Revenu #" + getId()
            + " | " + getDescription()
            + " | Source : " + source
            + " | +" + getMontant() + " DT"
            + " | " + getDate());
    }

    // ===== GETTERS / SETTERS =====
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    @Override
    public String toString() {
        return "Revenu{description='" + getDescription()
            + "', source='" + source
            + "', montant=+" + getMontant() + " DT}";
    }
}

package com.bibliotheque;

public class ItemPret {
    private String idLivre;
    private String titre;
    private int quantite;
    
    // Constructeur
    public ItemPret(String idLivre, String titre, int quantite) {
        this.idLivre = idLivre;
        this.titre = titre;
        this.quantite = quantite;
    }
    
    // Getters
    public String getIdLivre() { return idLivre; }
    public String getTitre() { return titre; }
    public int getQuantite() { return quantite; }
    
    // Setter pour quantité
    public void setQuantite(int quantite) { 
        this.quantite = quantite > 0 ? quantite : 1;
    }
    
    @Override
    public String toString() {
        return String.format("%s (x%d)", titre, quantite);
    }
} 
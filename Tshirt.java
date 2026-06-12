package Exo_POO1.Boutique;

public class Tshirt {
    private String couleur;
    private String nom;
    private double prix;
    private Taille taille;

    public enum Taille {
        S, M, L, XL, XXL
    }

    public Tshirt(String couleur, String nom, double prix, Taille taille) {
        this.couleur = couleur;
        this.nom = nom;
        this.prix = prix;
        this.taille = taille;
    }

    public String getCouleur() {
        return couleur;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public Taille getTaille() {
        return taille;
    }
}

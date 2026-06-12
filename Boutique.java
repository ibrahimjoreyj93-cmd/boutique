package Exo_POO1.Boutique;

import java.util.List;

public class Boutique {
    private List<Arrivage> listeArrivages;
    private List<Vente> listeVentes;

    public Boutique(List<Arrivage> listeArrivages, List<Vente> listeVentes) {
        this.listeArrivages = listeArrivages;
        this.listeVentes = listeVentes;
    }

    public List<Arrivage> getListeArrivages() {
        return listeArrivages;
    }

    public void setListeArrivages(List<Arrivage> listeArrivages) {
        this.listeArrivages = listeArrivages;
    }

    public List<Vente> getListeVentes() {
        return listeVentes;
    }

    public void setListeVentes(List<Vente> listeVentes) {
        this.listeVentes = listeVentes;
    }

    public int quantiteVendue(String modele) {
        int total = 0;
        for (Vente vente : listeVentes) {
            if (vente.getTshirt().getCouleur().equals(modele)) {
                total += vente.getQuantite();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return "Boutique{" +
                "listeArrivages=" + listeArrivages +
                ", listeVentes=" + listeVentes +
                '}';
    }
}
package Exo_POO1.Boutique;

public class Vente {
    private Client client;
    private Tshirt tshirt;
    private int quantite;
    private double prixVente;
    private String date;

    public Vente(Client client, Tshirt tshirt, int quantite, double prixVente, String date) {
        this.client = client;
        this.tshirt = tshirt;
        this.quantite = quantite;
        this.prixVente = prixVente;
        this.date = date;
    }

    public Client getClient() {
        return client;
    }

    public Tshirt getTshirt() {
        return tshirt;
    }

    public int getQuantite() {
        return quantite;
    }

    public double getPrixVente() {
        return prixVente;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Vente{" +
                "client=" + client +
                ", tshirt=" + tshirt +
                ", quantite=" + quantite +
                ", prixVente=" + prixVente +
                ", date='" + date + '\'' +
                '}';
    }
}

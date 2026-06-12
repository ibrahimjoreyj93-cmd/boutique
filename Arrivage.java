package Exo_POO1.Boutique;

public class Arrivage {
    private Tshirt tshirt;
    private int quantite;
    private String date;

    public Arrivage(Tshirt tshirt, int quantite, String date) {
        this.tshirt = tshirt;
        this.quantite = quantite;
        this.date = date;
    }

    public Tshirt getTshirt() {
        return tshirt;
    }

    public void setTshirt(Tshirt tshirt) {
        this.tshirt = tshirt;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Arrivage{" +
                "tshirt=" + tshirt +
                ", quantite=" + quantite +
                ", date='" + date + '\'' +
                '}';
    }
}
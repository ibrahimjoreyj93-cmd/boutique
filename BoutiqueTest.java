package Exo_POO1.Boutique;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoutiqueTest {

    @Test
    public void testQuantiteVendue() {
        Tshirt tshirtOrange = new Tshirt("orange", "T-shirt Basic", 10.0, Tshirt.Taille.M);
        Tshirt tshirtRouge = new Tshirt("rouge", "T-shirt Basic", 12.0, Tshirt.Taille.L);

        Client client1 = new Client(1, "Rakoto", "Jean", "Antananarivo", "0341234567");
        Client client2 = new Client(2, "Rabe", "Marie", "Mahajanga", "0339876543");

        List<Vente> ventes = new ArrayList<>();
        ventes.add(new Vente(client1, tshirtOrange, 2, 10.0, "10/06/2026"));
        ventes.add(new Vente(client2, tshirtRouge, 1, 12.0, "11/06/2026"));

        List<Arrivage> arrivages = new ArrayList<>();

        Boutique boutique = new Boutique(arrivages, ventes);

        assertEquals(2, boutique.quantiteVendue("orange"));
        assertEquals(1, boutique.quantiteVendue("rouge"));
        assertEquals(0, boutique.quantiteVendue("vert"));
    }
}
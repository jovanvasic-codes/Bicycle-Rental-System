package sistemske_operacije.korisnik;

import dbb.DBBroker;
import domen.Korisnik;
import domen.OpstiDomenskiObjekat;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SOUcitajKorisnika extends OpstaSO {

    List<OpstiDomenskiObjekat> korisnici;
    Korisnik korisnik;
    Korisnik rezultat;

    public SOUcitajKorisnika(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        korisnici = DBBroker.getInstanca().select(korisnik);
        List<Korisnik> lista = new ArrayList<>();
        korisnici.forEach(k -> lista.add((Korisnik) k));

        for (Korisnik k : lista) {
            if (k.getSifraKorisnika().equals(this.korisnik.getSifraKorisnika())) {
                rezultat = k;
                break;
            }
        }
    }

    public Korisnik getKorisnik() {
        return rezultat;
    }
}

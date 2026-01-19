/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemske_operacije.korisnik;

import dbb.DBBroker;
import domen.Korisnik;
import domen.OpstiDomenskiObjekat;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;

public class SONadjiKorisnike extends OpstaSO {

    Korisnik korisnik;
    boolean uspesno;
    List<Korisnik> rezultat;

    public SONadjiKorisnike(Korisnik korisnik) {
        this.korisnik = korisnik;
        rezultat = new ArrayList<>();

    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        List<OpstiDomenskiObjekat> korisnici = DBBroker.getInstanca().select(korisnik);

        korisnici.stream().forEach(korisnik1 -> {
            Korisnik k = (Korisnik) korisnik1;
            if (vratiPoUslovu(k)) {
                rezultat.add(k);
            }
        });

    }

    public List<Korisnik> getKorisnici() {
        return rezultat;
    }

    private boolean vratiPoUslovu(Korisnik k) {

        if (korisnik.getImeKorisnika().isEmpty() && korisnik.getPrezimeKorisnika().isEmpty() && korisnik.getSifraKorisnika() == -1L) {
            return false;
        }

        if (!korisnik.getImeKorisnika().isEmpty() && !k.getImeKorisnika().toLowerCase().contains(korisnik.getImeKorisnika().toLowerCase())) {
            return false;
        } else if (!korisnik.getPrezimeKorisnika().isEmpty() && !k.getPrezimeKorisnika().toLowerCase().contains(korisnik.getPrezimeKorisnika().toLowerCase())) {
            return false;
        } else if (korisnik.getSifraKorisnika() != -1L && korisnik.getSifraKorisnika().compareTo(k.getSifraKorisnika()) != 0) {
            return false;
        }

        return true;
    }

}

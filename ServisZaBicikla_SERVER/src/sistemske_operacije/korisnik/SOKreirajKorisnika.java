/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemske_operacije.korisnik;

import dbb.DBBroker;
import domen.Korisnik;
import sistemske_operacije.OpstaSO;


public class SOKreirajKorisnika extends OpstaSO {

    private Korisnik korisnik;

    public SOKreirajKorisnika(Korisnik korinsik) {
        this.korisnik = korinsik;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        DBBroker.getInstanca().insert(korisnik);

    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }
}

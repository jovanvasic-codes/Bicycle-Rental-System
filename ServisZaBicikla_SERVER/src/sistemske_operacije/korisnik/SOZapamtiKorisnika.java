/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemske_operacije.korisnik;

import dbb.DBBroker;
import domen.Korisnik;
import sistemske_operacije.OpstaSO;

/**
 *
 * @author Lav
 */
public class SOZapamtiKorisnika extends OpstaSO {

    private Korisnik korisnik;
    private boolean uspesno;

    public SOZapamtiKorisnika(Korisnik korisnik) {
        this.korisnik = korisnik;
    }
    
    
    
    @Override
    protected void executeSpecificOperation() throws Exception {
        
        uspesno = DBBroker.getInstanca().update(korisnik);
        
    }

    public boolean isUspesno() {
        return uspesno;
    }
    
    
    
}

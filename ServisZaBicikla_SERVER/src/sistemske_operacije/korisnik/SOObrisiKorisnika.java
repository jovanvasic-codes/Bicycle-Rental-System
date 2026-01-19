/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemske_operacije.korisnik;

import dbb.DBBroker;
import domen.Korisnik;
import sistemske_operacije.OpstaSO;


public class SOObrisiKorisnika extends OpstaSO {
    
    Korisnik korisnik;
    boolean uspesno;
    
    public SOObrisiKorisnika(Korisnik korisnik) {
        this.korisnik = korisnik;
        uspesno = false;
        
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        
        uspesno = DBBroker.getInstanca().delete(korisnik);
        
    }

    public boolean isUspesno() {
        return uspesno;
    }
    
    
    
    
}

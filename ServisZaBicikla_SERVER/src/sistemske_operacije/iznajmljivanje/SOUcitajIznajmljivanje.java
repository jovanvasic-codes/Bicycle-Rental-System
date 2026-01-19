package sistemske_operacije.iznajmljivanje;

import dbb.DBBroker;
import domen.OpstiDomenskiObjekat;
import domen.Iznajmljivanje;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SOUcitajIznajmljivanje extends OpstaSO {

    List<OpstiDomenskiObjekat> iznajmljivanja;
    Iznajmljivanje iznajmljivanje;
    Iznajmljivanje rezultat;
    
    public SOUcitajIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        iznajmljivanja = DBBroker.getInstanca().select(iznajmljivanje);
        System.out.println("Vraćena iznajmljivanja: " + iznajmljivanja.size() + " korisnik:" + iznajmljivanje.getKorisnik());
        
        List<Iznajmljivanje> lista = new ArrayList<>();
        System.out.println("Ovde 1");
        
        for (OpstiDomenskiObjekat obj : iznajmljivanja) {
            Iznajmljivanje iz = (Iznajmljivanje) obj;
            lista.add(iz);
        }

        System.out.println("Ovde 2");
        
        for (Iznajmljivanje iz : lista) {
            System.out.println("Provera: " + iz.getSifraIznajmljivanja() + " this: " + this.iznajmljivanje.getSifraIznajmljivanja());
            if (iz.getSifraIznajmljivanja().compareTo(this.iznajmljivanje.getSifraIznajmljivanja()) == 0) {
                System.out.println("Pronađeno!");
                rezultat = iz;
                break;
            }
        }
        
        System.out.println("Ovde 3");
    }

    public Iznajmljivanje getRezultat() {
        return rezultat;
    }
}

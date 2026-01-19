package sistemske_operacije.iznajmljivanje;

import dbb.DBBroker;
import domen.OpstiDomenskiObjekat;
import domen.Iznajmljivanje;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SONadjiIznajmljivanja extends OpstaSO {

    Iznajmljivanje iznajmljivanje;
    List<Iznajmljivanje> rezultat = new ArrayList<>();

    public SONadjiIznajmljivanja(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        List<OpstiDomenskiObjekat> iznajmljivanja = DBBroker.getInstanca().select(iznajmljivanje);
        
        for (OpstiDomenskiObjekat obj : iznajmljivanja) {
            Iznajmljivanje iz = (Iznajmljivanje) obj;
            if (vratiPoUslovu(iz)) {
                rezultat.add(iz);
            }
        }
    }

    private boolean vratiPoUslovu(Iznajmljivanje iz) {
        return iz.getKorisnik().getSifraKorisnika().compareTo(iznajmljivanje.getKorisnik().getSifraKorisnika()) == 0;
    }

    public List<Iznajmljivanje> getRezultat() {
        System.out.println("Gotovo!");
        return rezultat;
    }
}

package sistemske_operacije.stavka_iznajmljivanja;

import dbb.DBBroker;
import domen.OpstiDomenskiObjekat;
import domen.StavkaIznajmljivanja;
import domen.Iznajmljivanje;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SOUcitajStavkeIznajmljivanja extends OpstaSO {

    Iznajmljivanje iznajmljivanje;
    List<StavkaIznajmljivanja> stavkeIznajmljivanja;
    
    public SOUcitajStavkeIznajmljivanja(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
        stavkeIznajmljivanja = new ArrayList<>();
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        List<OpstiDomenskiObjekat> stavkeIznajmljivanjaDB = DBBroker.getInstanca().select(new StavkaIznajmljivanja());
        
        for (OpstiDomenskiObjekat stavka : stavkeIznajmljivanjaDB) {
            StavkaIznajmljivanja stav = (StavkaIznajmljivanja) stavka;
            if (stav.getIznajmljivanje().getSifraIznajmljivanja().compareTo(iznajmljivanje.getSifraIznajmljivanja()) == 0) {
                this.stavkeIznajmljivanja.add(stav);
            }
        }
    }

    public List<StavkaIznajmljivanja> getStavkeIznajmljivanja() {
        System.out.println("Dužina liste stavki: " + stavkeIznajmljivanja.size());
        return stavkeIznajmljivanja;
    }
}

package sistemske_operacije.iznajmljivanje;

import dbb.DBBroker;
import domen.Bicikl;
import domen.OpstiDomenskiObjekat;
import domen.StavkaIznajmljivanja;
import domen.Iznajmljivanje;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import sistemske_operacije.OpstaSO;
import sistemske_operacije.stavka_iznajmljivanja.SOUcitajStavkeIznajmljivanja;


public class SOVratiIznajmljivanjaBicikla extends OpstaSO {

    Bicikl bicikl;
    List<Iznajmljivanje> rezultat = new ArrayList<>();

    public SOVratiIznajmljivanjaBicikla(Bicikl b) {
        bicikl = b;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        List<OpstiDomenskiObjekat> opstiDomenskiObjeti = DBBroker.getInstanca().select(new Iznajmljivanje());

        for (OpstiDomenskiObjekat obj : opstiDomenskiObjeti) {
            try {
                Iznajmljivanje izn = (Iznajmljivanje) obj;
                SOUcitajStavkeIznajmljivanja ucitajStavkeIznajmljivanja = new SOUcitajStavkeIznajmljivanja(izn);
                ucitajStavkeIznajmljivanja.executeOperation();
                List<StavkaIznajmljivanja> stavkeIznajmljivanja = ucitajStavkeIznajmljivanja.getStavkeIznajmljivanja();
                
                System.out.println("Proslo 1");
                
                for (StavkaIznajmljivanja stavka : stavkeIznajmljivanja) {
                    if (bicikl.getSifraBicikla().compareTo(stavka.getBicikl().getSifraBicikla()) == 0) {
                        rezultat.add(izn);
                        System.out.println("Dodato iznajmljivanje!");
                    }
                }

            } catch (Exception ex) {
                Logger.getLogger(SOVratiIznajmljivanjaBicikla.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public List<Iznajmljivanje> getRezultat() {
        System.out.println("Kraj: " + rezultat.size() + " Rez: " + rezultat.getClass());
        return rezultat;
    }
}

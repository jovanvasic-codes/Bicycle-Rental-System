package sistemske_operacije.bicikl;

import dbb.DBBroker;
import domen.Bicikl;
import domen.GradskiBicikl;
import domen.OpstiDomenskiObjekat;
import domen.TerenskiBicikl;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SOUcitajBicikl extends OpstaSO {

    Bicikl bicikl;
    OpstiDomenskiObjekat rezultat;
    boolean terenskiBicikl;

    public SOUcitajBicikl(Bicikl bicikl) {
        this.bicikl = bicikl;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        
        List<OpstiDomenskiObjekat> tb = DBBroker.getInstanca().select(new TerenskiBicikl());
        for (OpstiDomenskiObjekat obj : tb) {
            TerenskiBicikl terenski = (TerenskiBicikl) obj;
            if (terenski.getBicikl().getSifraBicikla().compareTo(bicikl.getSifraBicikla()) == 0) {
                rezultat = terenski;
                terenskiBicikl = true;
                return;
            }
        }
        
        List<OpstiDomenskiObjekat> gb = DBBroker.getInstanca().select(new GradskiBicikl());
        for (OpstiDomenskiObjekat obj : gb) {
            GradskiBicikl gradski = (GradskiBicikl) obj;
            if (gradski.getBicikl().getSifraBicikla().compareTo(bicikl.getSifraBicikla()) == 0) {
                rezultat = gradski;
                terenskiBicikl = false;
                return;
            }
        }
    }

    public OpstiDomenskiObjekat getRezultat() {
        return rezultat;
    }

    public boolean isTerenskiBicikl() {
        return terenskiBicikl;
    }
}

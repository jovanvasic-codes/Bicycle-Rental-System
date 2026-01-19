package sistemske_operacije.bicikl;

import dbb.DBBroker;
import domen.Bicikl;
import domen.OpstiDomenskiObjekat;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SONadjiBicikla extends OpstaSO {

    Bicikl bicikl;
    List<OpstiDomenskiObjekat> bicikli;
    List<Bicikl> rezultat;

    public SONadjiBicikla(Bicikl bicikl) {
        this.bicikl = bicikl;
        rezultat = new ArrayList<>();
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        bicikli = DBBroker.getInstanca().select(new Bicikl());
        

        for (OpstiDomenskiObjekat obj : bicikli) {
            Bicikl b = (Bicikl) obj;
            if (vratiPoUslovu(b)) {
                rezultat.add(b);
            }
        }
    }

    private boolean vratiPoUslovu(Bicikl b) {

        if (bicikl.getNazivModela().isEmpty() && bicikl.getNazivProizvodjaca().isEmpty() && bicikl.getCenaPoDanu() == -1) {
            return false;
        }

        if (!bicikl.getNazivModela().isEmpty() && !b.getNazivModela().toLowerCase().contains(bicikl.getNazivModela().toLowerCase())) {
            return false;
        } else if (!bicikl.getNazivProizvodjaca().isEmpty() && !b.getNazivProizvodjaca().toLowerCase().contains(bicikl.getNazivProizvodjaca().toLowerCase())) {
            return false;
        } else if (bicikl.getCenaPoDanu() != -1 && bicikl.getCenaPoDanu() != b.getCenaPoDanu()) {
            return false;
        }

        return true;
    }

    public List<Bicikl> getRezultat() {
        return rezultat;
    }
}

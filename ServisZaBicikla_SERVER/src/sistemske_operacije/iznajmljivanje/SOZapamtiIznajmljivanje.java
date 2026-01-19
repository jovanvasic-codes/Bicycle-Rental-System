package sistemske_operacije.iznajmljivanje;

import domen.Iznajmljivanje;
import sistemske_operacije.OpstaSO;
import dbb.DBBroker;
import domen.Bicikl;
import domen.StavkaIznajmljivanja;
import java.sql.SQLException;
import java.util.List;

public class SOZapamtiIznajmljivanje extends OpstaSO {

    Iznajmljivanje iznajmljivanje;
    boolean uspesno;

    public SOZapamtiIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
        uspesno = false;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        List<StavkaIznajmljivanja> stavkeIznajmljivanja = iznajmljivanje.getStavkeIznajmljivanja();

        iznajmljivanje.izracunajUkupnuCenu();
        DBBroker.getInstanca().update(iznajmljivanje);
        uspesno = true;
    }

    public boolean isUspesno() {
        return uspesno;
    }
}

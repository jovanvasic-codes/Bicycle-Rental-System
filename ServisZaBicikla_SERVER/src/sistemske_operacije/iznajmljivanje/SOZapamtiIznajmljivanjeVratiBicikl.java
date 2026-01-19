package sistemske_operacije.iznajmljivanje;

import domen.Iznajmljivanje;
import sistemske_operacije.OpstaSO;
import dbb.DBBroker;
import domen.Bicikl;
import domen.StavkaIznajmljivanja;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SOZapamtiIznajmljivanjeVratiBicikl extends OpstaSO {

    Iznajmljivanje iznajmljivanje;
    boolean uspesno;

    public SOZapamtiIznajmljivanjeVratiBicikl(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
        uspesno = false;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        List<StavkaIznajmljivanja> stavkeIznajmljivanja = iznajmljivanje.getStavkeIznajmljivanja();

        stavkeIznajmljivanja.stream().forEach((stavka) -> {
            System.out.println(stavka);
            try {
                DBBroker.getInstanca().update(stavka);
                Bicikl b = stavka.getBicikl();
                b.setJeZauzet(false);
                DBBroker.getInstanca().update(b);
            } catch (SQLException ex) {
                uspesno = false;
                System.out.println("Nije uspeo update stavke iznajmljivanja!");
            }
            iznajmljivanje.izracunajUkupnuCenu();
            try {
                DBBroker.getInstanca().update(iznajmljivanje);
            } catch (SQLException ex) {
                uspesno = false;
                System.out.println("Nije uspeo update iznajmljivanja!");
            }
        });
        uspesno = true;
    }

    public boolean isUspesno() {
        return uspesno;
    }
}

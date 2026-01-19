package sistemske_operacije.iznajmljivanje;

import dbb.DBBroker;
import domen.Bicikl;
import domen.StavkaIznajmljivanja;
import domen.Iznajmljivanje;
import java.sql.*;
import java.util.List;
import sistemske_operacije.OpstaSO;

public class SOKreirajIznajmljivanje extends OpstaSO {

    boolean uspesno;
    Iznajmljivanje iznajmljivanje;

    public SOKreirajIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {

        PreparedStatement ps = DBBroker.getInstanca().insert(iznajmljivanje);
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            Long id = rs.getLong(1);
            iznajmljivanje.setSifraIznajmljivanja(id);
            uspesno = true;
        } else {
            uspesno = false;
        }

        List<StavkaIznajmljivanja> stavkeIznajmljivanja = iznajmljivanje.getStavkeIznajmljivanja();
        for (StavkaIznajmljivanja stavka : stavkeIznajmljivanja) {
            stavka.setIznajmljivanje(iznajmljivanje);
            try {
                DBBroker.getInstanca().insert(stavka);
                Bicikl b = stavka.getBicikl();
                b.setJeZauzet(true);
                DBBroker.getInstanca().update(b);
            } catch (SQLException ex) {
                ex.printStackTrace();
                System.out.println("Nije uspelo insertovanje stavki!");
            }
        }
    }

    public Iznajmljivanje getIznajmljivanje() {
        return iznajmljivanje;
    }

    public boolean isUspesno() {
        return uspesno;
    }

    public void setUspesno(boolean uspesno) {
        this.uspesno = uspesno;
    }

}

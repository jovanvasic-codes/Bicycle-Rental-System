package sistemske_operacije.bicikl;

import dbb.DBBroker;
import domen.Bicikl;
import sistemske_operacije.OpstaSO;


public class SOZapamtiBicikl extends OpstaSO {
    
    Bicikl bicikl;
    boolean uspesno;

    public SOZapamtiBicikl(Bicikl bicikl) {
        this.bicikl = bicikl;
        uspesno = false;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        uspesno = DBBroker.getInstanca().update(bicikl);
    }

    public boolean isUspesno() {
        return uspesno;
    }

    public Bicikl getBicikl() {
        return bicikl;
    }
}

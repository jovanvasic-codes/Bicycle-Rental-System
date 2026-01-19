package sistemske_operacije.bicikl.terenski;

import dbb.DBBroker;
import domen.TerenskiBicikl;
import sistemske_operacije.OpstaSO;


public class SOZapamtiTerenskiBicikl extends OpstaSO {
    
    TerenskiBicikl terenskiBicikl;
    boolean uspesno;
    
    public SOZapamtiTerenskiBicikl(TerenskiBicikl terenskiBicikl) {
        this.terenskiBicikl = terenskiBicikl;
        uspesno = false;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        uspesno = DBBroker.getInstanca().update(terenskiBicikl);
    }

    public boolean isUspesno() {
        return uspesno;
    }

    public TerenskiBicikl getTerenskiBicikl() {
        return terenskiBicikl;
    }
}

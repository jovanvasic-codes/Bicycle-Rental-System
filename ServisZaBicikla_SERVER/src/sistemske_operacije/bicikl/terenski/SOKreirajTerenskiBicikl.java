package sistemske_operacije.bicikl.terenski;

import dbb.DBBroker;
import domen.TerenskiBicikl;
import sistemske_operacije.OpstaSO;


public class SOKreirajTerenskiBicikl extends OpstaSO {
    
    TerenskiBicikl terenskiBicikl;

    public SOKreirajTerenskiBicikl(TerenskiBicikl terenskiBicikl) {
        this.terenskiBicikl = terenskiBicikl;
    }
   
    @Override
    protected void executeSpecificOperation() throws Exception {
        DBBroker.getInstanca().insert(terenskiBicikl);
    }

    public TerenskiBicikl getTerenskiBicikl() {
        return terenskiBicikl;
    }
}

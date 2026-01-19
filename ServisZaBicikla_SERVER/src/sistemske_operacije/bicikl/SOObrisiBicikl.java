package sistemske_operacije.bicikl;

import dbb.DBBroker;
import domen.Bicikl;
import sistemske_operacije.OpstaSO;


public class SOObrisiBicikl extends OpstaSO {
    
    Bicikl bicikl;
    boolean uspesno;

    public SOObrisiBicikl(Bicikl bicikl) {
        this.bicikl = bicikl;       
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        
        uspesno = DBBroker.getInstanca().delete(bicikl);
        
    }

    public boolean isUspesno() {
        return uspesno;
    }
}

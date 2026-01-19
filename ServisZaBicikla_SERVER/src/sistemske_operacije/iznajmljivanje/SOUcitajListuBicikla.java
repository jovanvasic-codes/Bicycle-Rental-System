package sistemske_operacije.iznajmljivanje;

import dbb.DBBroker;
import domen.Bicikl;
import domen.OpstiDomenskiObjekat;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SOUcitajListuBicikla extends OpstaSO {
    
    List<Bicikl> listaBicikala;

    public SOUcitajListuBicikla() {
        listaBicikala = new ArrayList<>();
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        
        List<OpstiDomenskiObjekat> lista = DBBroker.getInstanca().select(new Bicikl());
        for (OpstiDomenskiObjekat obj : lista) {
            Bicikl b = (Bicikl) obj;
            listaBicikala.add(b);
        }
    }

    public List<Bicikl> getListaBicikala() {
        return listaBicikala;
    }
}

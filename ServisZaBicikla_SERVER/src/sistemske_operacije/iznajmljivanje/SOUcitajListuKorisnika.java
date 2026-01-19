package sistemske_operacije.iznajmljivanje;

import dbb.DBBroker;
import domen.Korisnik;
import domen.OpstiDomenskiObjekat;
import java.util.ArrayList;
import java.util.List;
import sistemske_operacije.OpstaSO;


public class SOUcitajListuKorisnika extends OpstaSO {
    
    List<Korisnik> listaKorisnika;

    public SOUcitajListuKorisnika() {
        listaKorisnika = new ArrayList<>();
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        
        List<OpstiDomenskiObjekat> lista = DBBroker.getInstanca().select(new Korisnik());
        for (OpstiDomenskiObjekat obj : lista) {
            Korisnik k = (Korisnik) obj;
            listaKorisnika.add(k);
        }
    }

    public List<Korisnik> getListaKorisnika() {
        return listaKorisnika;
    }
}

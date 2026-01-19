package sistemske_operacije.login;

import dbb.DBBroker;
import domen.KorisnikAplikacije;
import domen.OpstiDomenskiObjekat;
import java.util.List;
import liste.ListaPrijavljenih;
import sistemske_operacije.OpstaSO;


public class SOLogin extends OpstaSO {

    KorisnikAplikacije korisnikAplikacije;
    
    public SOLogin(KorisnikAplikacije korisnikAplikacije) {
        this.korisnikAplikacije = korisnikAplikacije;
    }
        
    @Override
    protected void executeSpecificOperation() throws Exception {
        
        System.out.println("Usao u login proces!!");
        List<OpstiDomenskiObjekat> korisniciAplikacije = DBBroker.getInstanca().select(korisnikAplikacije);
        System.out.println("Broj korisnika u bazi: " + korisniciAplikacije.size());

        for (OpstiDomenskiObjekat obj : korisniciAplikacije) {
            System.out.println("Provera prijave...");
            KorisnikAplikacije ka = (KorisnikAplikacije) obj;
            
            if (ka.getKorisnickoIme().equals(this.korisnikAplikacije.getKorisnickoIme()) && 
                ka.getLozinka().equals(this.korisnikAplikacije.getLozinka())) {
                
                this.korisnikAplikacije = ka;
                ListaPrijavljenih.getInstanca().dodaj(this.korisnikAplikacije);
                System.out.println("Prijavljen korisnik + broj prijavljenih: " + ListaPrijavljenih.getInstanca().getPrijavljeni().size());
                return;
            }
        }
    }

    public KorisnikAplikacije getKorisnikAplikacije() {
        return korisnikAplikacije;
    }
}

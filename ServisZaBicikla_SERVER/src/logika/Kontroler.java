/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logika;

import config.Config;
import dbb.DBBroker;
import domen.Bicikl;
import domen.TerenskiBicikl;
import domen.GradskiBicikl;
import domen.Iznajmljivanje;
import domen.Korisnik;
import domen.KorisnikAplikacije;
import domen.OpstiDomenskiObjekat;
import domen.StavkaIznajmljivanja;
import forme.ServerskaForma;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.management.remote.JMXConnectorFactory;
import liste.ListaPrijavljenih;
import niti.PokretanjeServera;
import sistemske_operacije.korisnik.SOKreirajKorisnika;
import sistemske_operacije.korisnik.SONadjiKorisnike;
import sistemske_operacije.korisnik.SOObrisiKorisnika;
import sistemske_operacije.korisnik.SOUcitajKorisnika;
import sistemske_operacije.korisnik.SOZapamtiKorisnika;
import sistemske_operacije.bicikl.*;
import sistemske_operacije.bicikl.terenski.SOKreirajTerenskiBicikl;
import sistemske_operacije.bicikl.terenski.SOZapamtiTerenskiBicikl;
import sistemske_operacije.bicikl.gradski.SOKreirajGradskiBicikl;
import sistemske_operacije.bicikl.gradski.SOZapamtiGradskiBicikl;
import sistemske_operacije.login.SOLogin;
import sistemske_operacije.stavka_iznajmljivanja.SOUcitajStavkeIznajmljivanja;
import sistemske_operacije.iznajmljivanje.SOKreirajIznajmljivanje;
import sistemske_operacije.iznajmljivanje.SONadjiIznajmljivanja;
import sistemske_operacije.iznajmljivanje.SOUcitajIznajmljivanje;
import sistemske_operacije.iznajmljivanje.SOVratiIznajmljivanjaBicikla;
import sistemske_operacije.iznajmljivanje.SOZapamtiIznajmljivanje;
import sistemske_operacije.iznajmljivanje.SOZapamtiIznajmljivanjeVratiBicikl;

public class Kontroler {

    private static Kontroler instanca;
    private static PokretanjeServera ps;
    private ServerskaForma sf;

    private Kontroler() {
    }

    public static Kontroler getInstanca() {
        if (instanca == null) {
            instanca = new Kontroler();
        }
        return instanca;
    }

    public static void main(String[] args) {

        ServerskaForma sf = new ServerskaForma();
        sf.setVisible(true);

    }

    public void pokreniServer() {

        ps = new PokretanjeServera(Config.getInstanca().getPort());
        ps.start();

    }

    public void zaustaviServer() {

        ps.ugasiServer();

    }

    public void uspostaviKonekciju() {

        DBBroker.getInstanca().uspostaviKonekciju();

    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }

    public synchronized List<Bicikl> nadjiBicikle(Bicikl bicikl) throws Exception {
        SONadjiBicikla soNadjiBicikle = new SONadjiBicikla(bicikl);
        soNadjiBicikle.executeOperation();
        return soNadjiBicikle.getRezultat();
    }

    public synchronized OpstiDomenskiObjekat ucitajBicikl(Bicikl bicikl) throws Exception {
        bicikl = vratiBicikl(bicikl);
        SOUcitajBicikl soUcitajBicikl = new SOUcitajBicikl(bicikl);
        soUcitajBicikl.executeOperation();
        if (soUcitajBicikl.isTerenskiBicikl()) {
            return (TerenskiBicikl) soUcitajBicikl.getRezultat();
        }
        return (GradskiBicikl) soUcitajBicikl.getRezultat();
    }

    public synchronized boolean kreirajKorisnika(Korisnik korisnik) throws Exception {
        SOKreirajKorisnika k = new SOKreirajKorisnika(korisnik);
        k.executeOperation();
        return true;
    }

    public synchronized boolean zapamtiKorisnika(Korisnik korisnik) throws Exception {
        SOZapamtiKorisnika z = new SOZapamtiKorisnika(korisnik);
        z.executeOperation();
        return z.isUspesno();
    }

    public synchronized KorisnikAplikacije proveriKorisnika(KorisnikAplikacije korisnikAplikacije) throws Exception {
        SOLogin login = new SOLogin(korisnikAplikacije);
        login.executeOperation();
        sf.formirajTabelu();
        return login.getKorisnikAplikacije();
    }

    public synchronized Bicikl kreirajBicikl(Bicikl bicikl) throws Exception {
        SOKreirajBicikl soKreirajBicikl = new SOKreirajBicikl(bicikl);
        soKreirajBicikl.executeOperation();
        return soKreirajBicikl.getBicikl();
    }

    public synchronized boolean kreirajSpecijalizovanObjekatBicikla(OpstiDomenskiObjekat o) throws Exception {

        TerenskiBicikl terenskiBicikl;
        GradskiBicikl gradskiBicikl;

        if (o instanceof TerenskiBicikl) {
            terenskiBicikl = (TerenskiBicikl) o;
            SOKreirajTerenskiBicikl soKreirajTerenskiBicikl = new SOKreirajTerenskiBicikl(terenskiBicikl);
            Bicikl bicikl = kreirajBicikl(terenskiBicikl.getBicikl());
            terenskiBicikl.setBicikl(bicikl);
            soKreirajTerenskiBicikl.executeOperation();
            return true;
        }

        gradskiBicikl = (GradskiBicikl) o;
        SOKreirajGradskiBicikl soKreirajGradskiBicikl = new SOKreirajGradskiBicikl(gradskiBicikl);
        Bicikl bicikl = kreirajBicikl(gradskiBicikl.getBicikl());
        gradskiBicikl.setBicikl(bicikl);
        soKreirajGradskiBicikl.executeOperation();

        return true;
    }

    public synchronized boolean zapamtiBicikl(Bicikl bicikl) throws Exception {
        SOZapamtiBicikl soZapamtiBicikl = new SOZapamtiBicikl(bicikl);
        soZapamtiBicikl.executeOperation();
        return soZapamtiBicikl.isUspesno();
    }

    public synchronized boolean zapamtiSpecijalizovanObjekatBicikla(OpstiDomenskiObjekat o) throws Exception {

        TerenskiBicikl terenskiBicikl;
        GradskiBicikl gradskiBicikl;

        if (o instanceof TerenskiBicikl) {
            terenskiBicikl = (TerenskiBicikl) o;
            SOZapamtiTerenskiBicikl soZapamtiTerenskiBicikl = new SOZapamtiTerenskiBicikl(terenskiBicikl);
            boolean b = zapamtiBicikl(terenskiBicikl.getBicikl());
            if (b) {
                soZapamtiTerenskiBicikl.executeOperation();
                return soZapamtiTerenskiBicikl.isUspesno();
            }
            return false;
        }

        gradskiBicikl = (GradskiBicikl) o;
        SOZapamtiGradskiBicikl soZapamtiGradskiBicikl = new SOZapamtiGradskiBicikl(gradskiBicikl);
        boolean b = zapamtiBicikl(gradskiBicikl.getBicikl());
        if (b) {
            soZapamtiGradskiBicikl.executeOperation();
            return soZapamtiGradskiBicikl.isUspesno();
        }

        return false;
    }

    public synchronized boolean obrisiBicikl(Bicikl bicikl) throws Exception {
        SOObrisiBicikl soObrisiBicikl = new SOObrisiBicikl(bicikl);
        soObrisiBicikl.executeOperation();
        return soObrisiBicikl.isUspesno();
    }

    public synchronized List<Korisnik> nadjiKorisnike(Korisnik korisnik) throws Exception {
        SONadjiKorisnike soNadjiKorisnike = new SONadjiKorisnike(korisnik);
        soNadjiKorisnike.executeOperation();
        return soNadjiKorisnike.getKorisnici();
    }

    public synchronized Korisnik ucitajKorisnika(Korisnik korisnik) throws Exception {
        SOUcitajKorisnika soUcitajKorisnika = new SOUcitajKorisnika(korisnik);
        soUcitajKorisnika.executeOperation();
        return soUcitajKorisnika.getKorisnik();
    }

    public synchronized boolean obrisiKorisnika(Korisnik korisnik) throws Exception {
        if (proveriAktivnaIznajmljivanja(korisnik)) {
            System.out.println("logika.Kontroler.obrisiKorisnika()");
            SOObrisiKorisnika soObrisiKorisnika = new SOObrisiKorisnika(korisnik);
            soObrisiKorisnika.executeOperation();
            return soObrisiKorisnika.isUspesno();
        }
        return false;
    }

    public synchronized boolean izmeniKorisnika(Korisnik korisnik) throws Exception {
        SOZapamtiKorisnika soZapamtiKorisnika = new SOZapamtiKorisnika(korisnik);
        soZapamtiKorisnika.executeOperation();
        return soZapamtiKorisnika.isUspesno();
    }

    public synchronized boolean kreirajIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        SOKreirajIznajmljivanje soKreirajIznajmljivanje = new SOKreirajIznajmljivanje(iznajmljivanje);
        soKreirajIznajmljivanje.executeOperation();
        return soKreirajIznajmljivanje.isUspesno();
    }

    public synchronized List<Iznajmljivanje> nadjiIznajmljivanja(Korisnik korisnik) throws Exception {
        Iznajmljivanje iznajmljivanje = new Iznajmljivanje();
        iznajmljivanje.setKorisnik(korisnik);
        SONadjiIznajmljivanja soNadjiIznajmljivanja = new SONadjiIznajmljivanja(iznajmljivanje);
        soNadjiIznajmljivanja.executeOperation();
        return soNadjiIznajmljivanja.getRezultat();
    }

    public synchronized List<StavkaIznajmljivanja> ucitajIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        SOUcitajStavkeIznajmljivanja soUcitajStavkeIznajmljivanja = new SOUcitajStavkeIznajmljivanja(iznajmljivanje);
        soUcitajStavkeIznajmljivanja.executeOperation();
        return soUcitajStavkeIznajmljivanja.getStavkeIznajmljivanja();
    }

    public synchronized boolean zapamtiIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        SOZapamtiIznajmljivanje soZapamtiIznajmljivanje = new SOZapamtiIznajmljivanje(iznajmljivanje);
        soZapamtiIznajmljivanje.executeOperation();
        return soZapamtiIznajmljivanje.isUspesno();
    }
    
    public synchronized boolean zapamtiIznajmljivanjeVratiBicikl(Iznajmljivanje iznajmljivanje) throws Exception {
        SOZapamtiIznajmljivanjeVratiBicikl sOZapamtiIznajmljivanjeVratiBicikl = new SOZapamtiIznajmljivanjeVratiBicikl(iznajmljivanje);
        sOZapamtiIznajmljivanjeVratiBicikl.executeOperation();
        return sOZapamtiIznajmljivanjeVratiBicikl.isUspesno();
    }

    public synchronized boolean proveriAktivnaIznajmljivanja(Korisnik korisnik) throws Exception {
        Iznajmljivanje iznajmljivanje = new Iznajmljivanje();
        iznajmljivanje.setKorisnik(korisnik);
        System.out.println("Šifra korisnika kod iznajmljivanja: " + iznajmljivanje.getKorisnik().getSifraKorisnika());
        SONadjiIznajmljivanja nadjiIznajmljivanja = new SONadjiIznajmljivanja(iznajmljivanje);
        nadjiIznajmljivanja.executeOperation();
        List<Iznajmljivanje> iznajmljivanja = nadjiIznajmljivanja.getRezultat();

        for (Iznajmljivanje iz : iznajmljivanja) {
            SOUcitajStavkeIznajmljivanja soUcitajStavkeIznajmljivanja = new SOUcitajStavkeIznajmljivanja(iz);
            soUcitajStavkeIznajmljivanja.executeOperation();
            List<StavkaIznajmljivanja> stavkeIznajmljivanja = soUcitajStavkeIznajmljivanja.getStavkeIznajmljivanja();

            for (StavkaIznajmljivanja s : stavkeIznajmljivanja) {
                if (s.getStanje().equals("AKTIVNO")) {
                    return false;
                }
            }
        }
        return true;
    }

    public Bicikl vratiBiciklPoId(Bicikl bicikl) throws SQLException {
        DBBroker.getInstanca().uspostaviKonekciju();

        List<OpstiDomenskiObjekat> bicikli = DBBroker.getInstanca().select(new Bicikl());

        for (OpstiDomenskiObjekat o : bicikli) {
            Bicikl b = (Bicikl) o;

            if (b.getSifraBicikla().compareTo(bicikl.getSifraBicikla()) == 0) {
                DBBroker.getInstanca().zatvoriKonekciju();
                return b;
            }
        }

        DBBroker.getInstanca().zatvoriKonekciju();
        return null;
    }

    public Bicikl vratiBicikl(Bicikl bicikl) throws SQLException {
        DBBroker.getInstanca().uspostaviKonekciju();
        List<OpstiDomenskiObjekat> lista = DBBroker.getInstanca().select(new Bicikl());

        for (OpstiDomenskiObjekat o : lista) {
            Bicikl b = (Bicikl) o;
            if (b.getNazivModela().equals(bicikl.getNazivModela()) && b.getNazivProizvodjaca().equals(bicikl.getNazivProizvodjaca())) {
                System.out.println("MOJ---" + b);
                System.out.println("Uspelo je za bicikl najnoviji!");
                DBBroker.getInstanca().zatvoriKonekciju();
                return b;
            }
        }
        DBBroker.getInstanca().zatvoriKonekciju();
        return null;
    }

    public synchronized void odjavaKorisnika(KorisnikAplikacije korisnikAplikacije) {
        ListaPrijavljenih.getInstanca().obrisi(korisnikAplikacije);
        System.out.println("Korisnik aplikacije se odjavljuje...");
        sf.formirajTabelu();
    }

    public List<Iznajmljivanje> vratiIznajmljivanjaZaBicikl(Bicikl bicikl) throws Exception {
    SOVratiIznajmljivanjaBicikla bicikli = new SOVratiIznajmljivanjaBicikla(bicikl);
    bicikli.executeOperation();
    System.out.println("Poslato iz kontrolera");
    return bicikli.getRezultat();
}

}

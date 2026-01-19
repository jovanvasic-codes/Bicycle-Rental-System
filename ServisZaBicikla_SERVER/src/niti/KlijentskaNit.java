/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import dbb.DBBroker;
import domen.Bicikl;
import domen.TerenskiBicikl;
import domen.GradskiBicikl;
import domen.Iznajmljivanje;
import domen.Korisnik;
import domen.KorisnikAplikacije;
import domen.OpstiDomenskiObjekat;
import domen.StavkaIznajmljivanja;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import konstante.Operacija;
import static konstante.Operacija.ZAPAMTI_IZNAJMLJIVANJE;
import liste.ListaPrijavljenih;
import logika.Kontroler;
import sistemske_operacije.korisnik.SONadjiKorisnike;
import sistemske_operacije.korisnik.SOUcitajKorisnika;
import sistemske_operacije.bicikl.SONadjiBicikla;
import sistemske_operacije.bicikl.SOObrisiBicikl;
import sistemske_operacije.bicikl.SOUcitajBicikl;
import sistemske_operacije.iznajmljivanje.SONadjiIznajmljivanja;
import transfer.Odgovor;
import transfer.Zahtev;
import sistemske_operacije.korisnik.*;
import sistemske_operacije.iznajmljivanje.*;

public class KlijentskaNit extends Thread {

    Socket soket;
    boolean flag;

    public KlijentskaNit(Socket soket) {
        this.soket = soket;
        flag = true;
    }

    public Socket getSoket() {
        return soket;
    }

    @Override
    public void run() {

        try {
            izvrsiOperaciju();
        } catch (SQLException ex) {
            Logger.getLogger(KlijentskaNit.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(KlijentskaNit.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public void izvrsiOperaciju() throws SQLException, Exception {

        while (flag) {

            Zahtev zahtev = primiZahtev();
            Odgovor odgovor = new Odgovor();
            Operacija operacija = zahtev.getOperacija();

            switch (operacija) {

                case NOVA_OPERACIJA:
                    Bicikl noviBicikl = (Bicikl) zahtev.getParametar();
                    List<Iznajmljivanje> iznajmljivanja = Kontroler.getInstanca().vratiIznajmljivanjaZaBicikl(noviBicikl);
                    odgovor.setOdgovor(iznajmljivanja);
                    System.out.println("Poslato iz niti!");
                    break;

                case NADJI_BICIKLE:
                    Bicikl bicikl = (Bicikl) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().nadjiBicikle(bicikl));
                    break;

                case UCITAJ_BICIKL:
                    Bicikl biciklZaUcitavanje = (Bicikl) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().ucitajBicikl(biciklZaUcitavanje));
                    break;

                case LOGIN:
                    KorisnikAplikacije korisnikAplikacije = (KorisnikAplikacije) zahtev.getParametar();
                    KorisnikAplikacije rez = Kontroler.getInstanca().proveriKorisnika(korisnikAplikacije);
                    odgovor.setOdgovor(rez);
                    break;

                case KREIRAJ_BICIKL:
                    OpstiDomenskiObjekat ob = (OpstiDomenskiObjekat) zahtev.getParametar();
                    boolean b = Kontroler.getInstanca().kreirajSpecijalizovanObjekatBicikla(ob);
                    System.out.println("Boolean b: " + b);
                    odgovor.setOdgovor(b ? "ok" : "ne");
                    break;

                case OBRISI_BICIKL:
                    Bicikl biciklZaBrisanje = (Bicikl) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().obrisiBicikl(biciklZaBrisanje));
                    break;

                case VRATI_BICIKL_ID:
                    Bicikl biciklId = (Bicikl) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().vratiBiciklPoId(biciklId));
                    break;

                case NADJI_KORISNIKE:
                    Korisnik korisnikZaPronalazenje = (Korisnik) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().nadjiKorisnike(korisnikZaPronalazenje));
                    break;

                case VRATI_SVA_IZNAJMLJIVANJA_KORISNIKA:
                    Korisnik primarniKorisnik = (Korisnik) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().nadjiIznajmljivanja(primarniKorisnik));
                    break;

                case UCITAJ_KORISNIKA:
                    Korisnik korisnikZaUcitavanje = (Korisnik) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().ucitajKorisnika(korisnikZaUcitavanje));
                    break;

                case OBRISI_KORISNIKA:
                    Korisnik korisnikZaBrisanje = (Korisnik) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().obrisiKorisnika(korisnikZaBrisanje));
                    break;

                case KREIRAJ_KORISNIKA:
                    Korisnik korisnikZaKreiranje = (Korisnik) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().kreirajKorisnika(korisnikZaKreiranje));
                    break;

                case IZMENI_KORISNIKA:
                    Korisnik korisnikZaIzmenu = (Korisnik) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().izmeniKorisnika(korisnikZaIzmenu));
                    break;

                case KREIRAJ_IZNAJMLJIVANJE:
                    Iznajmljivanje iznajmljivanjeZaKreiranje = (Iznajmljivanje) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().kreirajIznajmljivanje(iznajmljivanjeZaKreiranje));
                    break;

                case VRATI_STAVKE_IZNAJMLJIVANJA:
                    Iznajmljivanje iznajmljivanjeVratiStavku = (Iznajmljivanje) zahtev.getParametar();
                    System.out.println("Klijentska nit iznajmljivanje: " + iznajmljivanjeVratiStavku.getSifraIznajmljivanja());
                    odgovor.setOdgovor(Kontroler.getInstanca().ucitajIznajmljivanje(iznajmljivanjeVratiStavku));
                    break;

                case ZAPAMTI_IZNAJMLJIVANJE:
                    Iznajmljivanje zapamtiIznajmljivanje = (Iznajmljivanje) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().zapamtiIznajmljivanje(zapamtiIznajmljivanje));
                    break;
                case ZAPAMTI_IZNAJMLJIVANJE_VRATI_BICIKL:
                    Iznajmljivanje zapamtiIznajmljivanjeVratiBicikl = (Iznajmljivanje) zahtev.getParametar();
                    odgovor.setOdgovor(Kontroler.getInstanca().zapamtiIznajmljivanjeVratiBicikl(zapamtiIznajmljivanjeVratiBicikl));
                    break;

                case ODJAVA:
                    KorisnikAplikacije korisnikOdjava = (KorisnikAplikacije) zahtev.getParametar();
                    Kontroler.getInstanca().odjavaKorisnika(korisnikOdjava);
                    break;

            }

            posaljiOdgovor(odgovor);
        }

    }

    public Zahtev primiZahtev() {

        try {
            ObjectInputStream ois = new ObjectInputStream(soket.getInputStream());
            return (Zahtev) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(KlijentskaNit.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(KlijentskaNit.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public void posaljiOdgovor(Odgovor odgovor) {

        try {
            ObjectOutputStream oos = new ObjectOutputStream(soket.getOutputStream());
            oos.writeObject(odgovor);
        } catch (IOException ex) {
            Logger.getLogger(KlijentskaNit.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

}

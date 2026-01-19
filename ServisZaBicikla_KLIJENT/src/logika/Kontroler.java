/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logika;

import domen.Bicikl;
import domen.TerenskiBicikl;
import domen.GradskiBicikl;
import domen.Korisnik;
import domen.KorisnikAplikacije;
import domen.OpstiDomenskiObjekat;
import domen.StavkaIznajmljivanja;
import domen.Iznajmljivanje;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import konstante.Operacija;
import transfer.Odgovor;
import transfer.Zahtev;

public class Kontroler {

    private Socket soket;
    private static Kontroler instanca;

    private Kontroler() {

        try {
            soket = new Socket("localhost", 9000);
            System.out.println("Klijentski soket se podigao...");

        } catch (IOException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public static Kontroler getInstanca() {
        if (instanca == null) {
            instanca = new Kontroler();
        }
        return instanca;
    }

    public List<Bicikl> vratiBicikle(Bicikl b) {
        Zahtev zahtev = new Zahtev(b, Operacija.NADJI_BICIKLE);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        List<Bicikl> rezultat = (List<Bicikl>) odgovor.getOdgovor();

        return rezultat;
    }

    public OpstiDomenskiObjekat vratiDetaljeBicikla(Bicikl bicikl) {
        Zahtev zahtev = new Zahtev(bicikl, Operacija.UCITAJ_BICIKL);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        OpstiDomenskiObjekat opsti = (OpstiDomenskiObjekat) odgovor.getOdgovor();

        return opsti;
    }

    public Bicikl vratiBiciklId(Bicikl bicikl) {
        Zahtev zahtev = new Zahtev(bicikl, Operacija.VRATI_BICIKL_ID);
        Kontroler.getInstanca().posaljiZahtev(zahtev);
        Odgovor odgovor = Kontroler.getInstanca().primiOdgovor();

        return (Bicikl) odgovor.getOdgovor();
    }

    public boolean obrisiBicikl(Bicikl bicikl) {
        Zahtev zahtev = new Zahtev(bicikl, Operacija.OBRISI_BICIKL);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();

        return (boolean) odgovor.getOdgovor();
    }

    public String kreirajTerenskiBicikl(TerenskiBicikl terenskiBicikl) {
        Zahtev z = new Zahtev(terenskiBicikl, Operacija.KREIRAJ_BICIKL);
        posaljiZahtev(z);
        Odgovor odgovor = primiOdgovor();

        return (String) odgovor.getOdgovor();
    }

    public String kreirajGradskiBicikl(GradskiBicikl gradskiBicikl) {
        Zahtev z = new Zahtev(gradskiBicikl, Operacija.KREIRAJ_BICIKL);
        posaljiZahtev(z);
        Odgovor odgovor = primiOdgovor();

        return (String) odgovor.getOdgovor();
    }

    public boolean kreirajKorisnika(Korisnik korisnik) {
        Zahtev zahtev = new Zahtev(korisnik, Operacija.KREIRAJ_KORISNIKA);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        return (boolean) odgovor.getOdgovor();
    }

    public boolean izmeniKorisnika(Korisnik korisnik) {
        Zahtev zahtev = new Zahtev(korisnik, Operacija.IZMENI_KORISNIKA);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        return (boolean) odgovor.getOdgovor();
    }

    public Korisnik ucitajKorisnika(Korisnik korisnik) {
        Zahtev zahtev = new Zahtev(korisnik, Operacija.UCITAJ_KORISNIKA);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        return (Korisnik) odgovor.getOdgovor();
    }

    public boolean obrisiKorisnika(Korisnik korisnik) {
        Zahtev zahtev = new Zahtev(korisnik, Operacija.OBRISI_KORISNIKA);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();

        return (boolean) odgovor.getOdgovor();
    }

    public List<Korisnik> nadjiKorisnike(Korisnik korisnik) {
        Zahtev zahtev = new Zahtev(korisnik, Operacija.NADJI_KORISNIKE);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();

        return (List<Korisnik>) odgovor.getOdgovor();
    }

    public boolean kreirajIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        Zahtev zahtev = new Zahtev(iznajmljivanje, Operacija.KREIRAJ_IZNAJMLJIVANJE);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        boolean uspesno = (boolean) odgovor.getOdgovor();
        return uspesno;
    }

    public boolean zapamtiIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        Zahtev zahtev = new Zahtev(iznajmljivanje, Operacija.ZAPAMTI_IZNAJMLJIVANJE);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        return (boolean) odgovor.getOdgovor();
    }

    public boolean zapamtiIznajmljivanjeVratiBicikl(Long sifra, Iznajmljivanje iznajmljivanje, List<StavkaIznajmljivanja> stavkeIznajmljivanja) {
        stavkeIznajmljivanja.forEach((stavka) -> {
            if (sifra.compareTo(stavka.getBicikl().getSifraBicikla()) == 0) {
                stavka.setStanje("VRACEN");
                System.out.println("logika.Kontroler.zapamtiIznajmljivanjeVratiBicikl()" + " DESILO SE, postavljen je na neaktivno ali na lokalnoj");
            }
        });

        iznajmljivanje.setStavkeIznajmljivanja(stavkeIznajmljivanja);
        Zahtev zahtev = new Zahtev(iznajmljivanje, Operacija.ZAPAMTI_IZNAJMLJIVANJE_VRATI_BICIKL);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();

        return (boolean) odgovor.getOdgovor();
    }

    public List<Iznajmljivanje> vratiSvaIznajmljivanjaKorisnika(Korisnik korisnik) {
        Zahtev zahtev = new Zahtev(korisnik, Operacija.VRATI_SVA_IZNAJMLJIVANJA_KORISNIKA);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();

        return (List<Iznajmljivanje>) odgovor.getOdgovor();
    }

    public List<StavkaIznajmljivanja> vratiStavkeIznajmljivanja(Iznajmljivanje iznajmljivanje) {
        Zahtev zahtev = new Zahtev(iznajmljivanje, Operacija.VRATI_STAVKE_IZNAJMLJIVANJA);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();

        return (List<StavkaIznajmljivanja>) odgovor.getOdgovor();
    }

    public KorisnikAplikacije login(KorisnikAplikacije korisnikAplikacije) {
        Zahtev zahtev = new Zahtev(korisnikAplikacije, Operacija.LOGIN);
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();

        return (KorisnikAplikacije) odgovor.getOdgovor();
    }

    public void odjava(KorisnikAplikacije korisnikAplikacije) throws IOException {
        Zahtev zahtev = new Zahtev(korisnikAplikacije, Operacija.ODJAVA);
        posaljiZahtev(zahtev);
        System.out.println("Soket se zatvara...");
        soket.close();
        System.exit(0);
    }

    public void zatvoriKonekciju() throws IOException {

        System.out.println("Soket se zatvara...");
        soket.close();

    }

    public List<Iznajmljivanje> novaMetoda(Bicikl bicikl) {
        Zahtev zahtev = new Zahtev(bicikl, Operacija.NOVA_OPERACIJA);
        System.out.println("Bicikl: " + bicikl.getSifraBicikla());
        posaljiZahtev(zahtev);
        Odgovor odgovor = primiOdgovor();
        System.out.println("Primio klijent~: " + odgovor.getClass());
        List<Iznajmljivanje> lista = (List<Iznajmljivanje>) odgovor.getOdgovor();
        return lista;
    }

    public Odgovor primiOdgovor() {

        try {
            ObjectInputStream ois = new ObjectInputStream(soket.getInputStream());
            return (Odgovor) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public void posaljiZahtev(Zahtev zahtev) {

        try {
            ObjectOutputStream oos = new ObjectOutputStream(soket.getOutputStream());
            oos.writeObject(zahtev);
        } catch (IOException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

}

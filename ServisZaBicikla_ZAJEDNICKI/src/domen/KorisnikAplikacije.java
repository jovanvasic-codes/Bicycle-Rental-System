/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import domen.OpstiDomenskiObjekat;


public class KorisnikAplikacije extends OpstiDomenskiObjekat {

    private long sifraKorisnika;
    private String korisnickoIme;
    private String lozinka;
    private String ime;
    private String prezime;

    public KorisnikAplikacije() {
    }

    public KorisnikAplikacije(long sifraKorisnika, String korisnickoIme, String lozinka, String ime, String prezime) {
        this.sifraKorisnika = sifraKorisnika;
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
        this.ime = ime;
        this.prezime = prezime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public long getSifraKorisnika() {
        return sifraKorisnika;
    }

    public void setSifraKorisnika(long sifraKorisnika) {
        this.sifraKorisnika = sifraKorisnika;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    @Override
    public String getNazivTabele() {
        return "korisnik_aplikacije";
    }

    @Override
    public String getAlijas() {
        return " ka ";
    }

    @Override
    public String getJoin() {
        return "";
    }

    @Override
    public ArrayList<OpstiDomenskiObjekat> getListuSvih(ResultSet rs) throws SQLException {
        ArrayList<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            KorisnikAplikacije korisnikAplikacije = new KorisnikAplikacije(
                    rs.getLong("sifra_korisnika"),
                    rs.getString("korisnicko_ime"),
                    rs.getString("lozinka"),
                    rs.getString("ime"),
                    rs.getString("prezime")
            );
            lista.add(korisnikAplikacije);
        }
        rs.close();
        return lista;
    }

    @Override
    public String getKoloneZaInsert() {
        return " (korisnickoIme, lozinka, ime, prezime) ";
    }

    @Override
    public String getVrednostZaPrimarniKljuc() {
        return " sifraKorisnika = " + sifraKorisnika;
    }

    @Override
    public String getVrednostiZaInsert() {
        return "'" + korisnickoIme + "', '" + lozinka + "', '" + ime + "', '" + prezime + "'";
    }

    @Override
    public String getVrednostiZaUpdate() {
        return " korisnickoIme='" + korisnickoIme + "', lozinka='" + lozinka + "', ime='" + ime + "', prezime='" + prezime + "'";
    }

    @Override
    public String getUslov() {
        return " ORDER BY ka.ime ASC";
    }

    @Override
    public String toString() {
        return "Korisnik - " + " sifra korisnika: " + sifraKorisnika + ", korisnicko ime: " + korisnickoIme
                + ", lozinka: " + lozinka + ", ime: " + ime + ", prezime: " + prezime;
    }

}

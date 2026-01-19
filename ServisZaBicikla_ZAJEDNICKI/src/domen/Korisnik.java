/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class Korisnik extends OpstiDomenskiObjekat {

    private Long sifraKorisnika;
    private String imeKorisnika;
    private String prezimeKorisnika;
    private String adresaKorisnika;
    private String brojTelefonaKorinsika;
    private LocalDate datumRodjenjaKorisnika;

    public Korisnik() {
    }

    public Korisnik(Long sifraKorisnika) {
        this.sifraKorisnika = sifraKorisnika;
    }

    public Korisnik(Long sifraKorisnika, String imeKorisnika, String prezimeKorisnika, String adresaKorisnika, String brojTelefonaKorinsika, LocalDate datumRodjenjaKorisnika) {
        this.sifraKorisnika = sifraKorisnika;
        this.imeKorisnika = imeKorisnika;
        this.prezimeKorisnika = prezimeKorisnika;
        this.adresaKorisnika = adresaKorisnika;
        this.brojTelefonaKorinsika = brojTelefonaKorinsika;
        this.datumRodjenjaKorisnika = datumRodjenjaKorisnika;
    }

    public Long getSifraKorisnika() {
        return sifraKorisnika;
    }

    public void setSifraKorisnika(Long sifraKorisnika) {
        this.sifraKorisnika = sifraKorisnika;
    }

    public String getImeKorisnika() {
        return imeKorisnika;
    }

    public void setImeKorisnika(String imeKorisnika) {
        this.imeKorisnika = imeKorisnika;
    }

    public String getPrezimeKorisnika() {
        return prezimeKorisnika;
    }

    public void setPrezimeKorisnika(String prezimeKorisnika) {
        this.prezimeKorisnika = prezimeKorisnika;
    }

    public String getAdresaKorisnika() {
        return adresaKorisnika;
    }

    public void setAdresaKorisnika(String adresaKorisnika) {
        this.adresaKorisnika = adresaKorisnika;
    }

    public String getBrojTelefonaKorinsika() {
        return brojTelefonaKorinsika;
    }

    public void setBrojTelefonaKorinsika(String brojTelefonaKorinsika) {
        this.brojTelefonaKorinsika = brojTelefonaKorinsika;
    }

    public LocalDate getDatumRodjenjaKorisnika() {
        return datumRodjenjaKorisnika;
    }

    public void setDatumRodjenjaKorisnika(LocalDate datumRodjenjaKorisnika) {
        this.datumRodjenjaKorisnika = datumRodjenjaKorisnika;
    }

    @Override
    public String getNazivTabele() {
        return "korisnik";
    }

    @Override
    public String getAlijas() {
        return " k ";
    }

    @Override
    public String getJoin() {
        return "";
    }

    @Override
    public ArrayList<OpstiDomenskiObjekat> getListuSvih(ResultSet rs) throws SQLException {
        ArrayList<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Korisnik korisnik = new Korisnik(
                    rs.getLong("sifra_korisnika"),
                    rs.getString("ime_korisnika"),
                    rs.getString("prezime_korisnika"),
                    rs.getString("adresa_korisnika"),
                    rs.getString("broj_telefona_korisnika"),
                    rs.getDate("datum_rodjenja_korisnika").toLocalDate()
            );
            lista.add(korisnik);
        }
        rs.close();
        return lista;
    }

    @Override
    public String getKoloneZaInsert() {
        return " (ime_korisnika, prezime_korisnika, adresa_korisnika, broj_telefona_korisnika, datum_rodjenja_korisnika) ";
    }

    @Override
    public String getVrednostZaPrimarniKljuc() {
        return " sifra_korisnika = " + sifraKorisnika;
    }

    @Override
    public String getVrednostiZaInsert() {
        return "'" + imeKorisnika + "', '" + prezimeKorisnika + "', '" + adresaKorisnika + "', '" + brojTelefonaKorinsika + "', '" + datumRodjenjaKorisnika + "'";
    }

    @Override
    public String getVrednostiZaUpdate() {
        return " ime_korisnika='" + imeKorisnika + "', prezime_korisnika='" + prezimeKorisnika + "', adresa_korisnika='" + adresaKorisnika + "', broj_telefona_korisnika='" + brojTelefonaKorinsika + "', datum_rodjenja_korisnika='" + datumRodjenjaKorisnika + "' ";
    }

    @Override
    public String getUslov() {
        return " ORDER BY k.ime_korisnika ASC";
    }

    @Override
    public String toString() {
        return "Korisnik- " + " sifra korisnika: " + sifraKorisnika + "," + " ime korisnika: " + imeKorisnika + "," + " prezime korisnika: " + prezimeKorisnika
                + "," + " adresa korisnika: " + adresaKorisnika + "," + " broj telefona korisnika: " + brojTelefonaKorinsika + ","
                + " datum rodjenja korisnika: " + datumRodjenjaKorisnika;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.sifraKorisnika);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Korisnik other = (Korisnik) obj;
        return Objects.equals(this.sifraKorisnika, other.sifraKorisnika);
    }

}

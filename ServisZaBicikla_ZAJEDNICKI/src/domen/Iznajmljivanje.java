/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Iznajmljivanje extends OpstiDomenskiObjekat {

    private Long sifraIznajmljivanja;
    private LocalDate datumPocetkaIznajmljivanja = LocalDate.now();
    private LocalDate datumZavrsetkaIznajmljivanja = datumPocetkaIznajmljivanja.plusDays(3);
    private int ukupnaCena;
    private Korisnik korisnik;
    private List<StavkaIznajmljivanja> stavkeIznajmljivanja = new ArrayList<>();

    public Iznajmljivanje() {
    }

    public Iznajmljivanje(Long sifraIznajmljivanja) {
        this.sifraIznajmljivanja = sifraIznajmljivanja;
    }

    public Iznajmljivanje(Long sifraIznajmljivanja, LocalDate datumPocetkaIznajmljivanja, LocalDate datumZavrsetkaIznajmljivanja, int ukupnaCena,
            Korisnik korisnik) {
        this.sifraIznajmljivanja = sifraIznajmljivanja;
        this.datumPocetkaIznajmljivanja = datumPocetkaIznajmljivanja;
        this.datumZavrsetkaIznajmljivanja = datumZavrsetkaIznajmljivanja;
        this.ukupnaCena = ukupnaCena;
        this.korisnik = korisnik;
    }
    
    public Korisnik getKorisnik() {
        return korisnik;
    }
    
    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }
    
    public Long getSifraIznajmljivanja() {
        return sifraIznajmljivanja;
    }
    
    public void setSifraIznajmljivanja(Long sifraIznajmljivanja) {
        this.sifraIznajmljivanja = sifraIznajmljivanja;
    }
    
    public LocalDate getDatumPocetkaIznajmljivanja() {
        return datumPocetkaIznajmljivanja;
    }
    
    public void setDatumPocetkaIznajmljivanja(LocalDate datumPocetkaIznajmljivanja) {
        this.datumPocetkaIznajmljivanja = datumPocetkaIznajmljivanja;
    }
    
    public LocalDate getDatumZavrsetkaIznajmljivanja() {
        return datumZavrsetkaIznajmljivanja;
    }
    
    public void setDatumZavrsetkaIznajmljivanja(LocalDate datumZavrsetkaIznajmljivanja) {
        this.datumZavrsetkaIznajmljivanja = datumZavrsetkaIznajmljivanja;
    }
    
    public int getUkupnaCena() {
        return ukupnaCena;
    }
    
    public void setUkupnaCena(int ukupnaCena) {
        this.ukupnaCena = ukupnaCena;
    }
    
    public List<StavkaIznajmljivanja> getStavkeIznajmljivanja() {
        return stavkeIznajmljivanja;
    }
    
    public void setStavkeIznajmljivanja(List<StavkaIznajmljivanja> stavkeIznajmljivanja) {
        this.stavkeIznajmljivanja = stavkeIznajmljivanja;
    }
    
    @Override
    public String getNazivTabele() {
        return "iznajmljivanje";
    }
    
    @Override
    public String getAlijas() {
        return " i ";
    }
    
    @Override
    public String getJoin() {
        return " JOIN korisnik k ON (i.sifra_korisnika = k.sifra_korisnika) ";
    }
    
    @Override
    public ArrayList<OpstiDomenskiObjekat> getListuSvih(ResultSet rs) throws SQLException {
        ArrayList<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Korisnik korisnik = new Korisnik();
            korisnik.setSifraKorisnika(rs.getLong("sifra_korisnika"));
            
            Iznajmljivanje iznajmljivanje = new Iznajmljivanje(
                    rs.getLong("sifra_iznajmljivanja"),
                    rs.getDate("datum_pocetka_iznajmljivanja").toLocalDate(),
                    rs.getDate("datum_zavrsetka_iznajmljivanja").toLocalDate(),
                    rs.getInt("ukupna_cena"),
                    korisnik
            );
            lista.add(iznajmljivanje);
        }
        rs.close();
        return lista;
    }
    
    @Override
    public String getKoloneZaInsert() {
        return " (datum_pocetka_iznajmljivanja, datum_zavrsetka_iznajmljivanja, ukupna_cena, sifra_korisnika) ";
    }
    
    @Override
    public String getVrednostZaPrimarniKljuc() {
        return " sifra_iznajmljivanja = " + sifraIznajmljivanja;
    }
    
    @Override
    public String getVrednostiZaInsert() {
        return "'" + datumPocetkaIznajmljivanja + "', '" + datumZavrsetkaIznajmljivanja + "', " + ukupnaCena + ", " + korisnik.getSifraKorisnika();
    }
    
    @Override
    public String getVrednostiZaUpdate() {
        return " datum_pocetka_iznajmljivanja='" + datumPocetkaIznajmljivanja + "', datum_zavrsetka_iznajmljivanja='" + datumZavrsetkaIznajmljivanja
                + "', ukupna_cena=" + ukupnaCena + ", sifra_korisnika=" + korisnik.getSifraKorisnika();
    }
    
    @Override
    public String getUslov() {
        return " ORDER BY i.datum_pocetka_iznajmljivanja ASC";
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + Objects.hashCode(this.sifraIznajmljivanja);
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
        final Iznajmljivanje other = (Iznajmljivanje) obj;
        return Objects.equals(this.sifraIznajmljivanja, other.sifraIznajmljivanja);
    }
    
    @Override
    public String toString() {
        return "sifra iznajmljivanja: " + sifraIznajmljivanja + " datum pocetka iznajmljivanja: " + datumPocetkaIznajmljivanja
                + " datum zavrsetka iznajmljivanja: " + datumZavrsetkaIznajmljivanja + " ukupna cena: " + ukupnaCena
                + " sifra_korisnika: " + korisnik.getSifraKorisnika() + " stavke iznajmljivanja: " + stavkeIznajmljivanja;
    }
    
    public void izracunajUkupnuCenu() {
        int novaCena = 0;
        long brojDana = datumZavrsetkaIznajmljivanja.toEpochDay() - datumPocetkaIznajmljivanja.toEpochDay();
        for (StavkaIznajmljivanja stavka : stavkeIznajmljivanja) {
            if (stavka.getStanje().equals("VRACEN")) {
                continue;
            }
            novaCena += stavka.getBicikl().getCenaPoDanu() * brojDana;
        }
        this.ukupnaCena = novaCena;
    }
    
}

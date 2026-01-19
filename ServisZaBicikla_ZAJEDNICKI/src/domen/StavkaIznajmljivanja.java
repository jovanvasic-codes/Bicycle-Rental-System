/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StavkaIznajmljivanja extends OpstiDomenskiObjekat {

    private Long sifraStavkeIznajmljivanja;
    private Iznajmljivanje iznajmljivanje;
    private String stanje = "IZNAJMLJEN";
    private Bicikl bicikl;

    public StavkaIznajmljivanja() {
    }

    public StavkaIznajmljivanja(Long sifraStavkeIznajmljivanja, Iznajmljivanje iznajmljivanje, String stanje, Bicikl bicikl) {
        this.sifraStavkeIznajmljivanja = sifraStavkeIznajmljivanja;
        this.iznajmljivanje = iznajmljivanje;
        this.stanje = stanje;
        this.bicikl = bicikl;
    }

    public Bicikl getBicikl() {
        return bicikl;
    }

    public void setBicikl(Bicikl bicikl) {
        this.bicikl = bicikl;
    }

    public Long getSifraStavkeIznajmljivanja() {
        return sifraStavkeIznajmljivanja;
    }

    public void setSifraStavkeIznajmljivanja(Long sifraStavkeIznajmljivanja) {
        this.sifraStavkeIznajmljivanja = sifraStavkeIznajmljivanja;
    }

    public Iznajmljivanje getIznajmljivanje() {
        return iznajmljivanje;
    }

    public void setIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
    }

    public String getStanje() {
        return stanje;
    }

    public void setStanje(String stanje) {
        this.stanje = stanje;
    }

    @Override
    public String getNazivTabele() {
        return "stavka_iznajmljivanja";
    }

    @Override
    public String getAlijas() {
        return " si ";
    }

    @Override
    public String getJoin() {
        return " JOIN iznajmljivanje i ON (si.sifra_iznajmljivanja = i.sifra_iznajmljivanja) JOIN bicikl b ON (b.sifra_bicikla = si.sifra_bicikla) ";
    }

    @Override
    public ArrayList<OpstiDomenskiObjekat> getListuSvih(ResultSet rs) throws SQLException {
        ArrayList<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Iznajmljivanje iznajmljivanje = new Iznajmljivanje(
                    rs.getLong("i.sifra_iznajmljivanja"),
                    rs.getDate("datum_pocetka_iznajmljivanja").toLocalDate(),
                    rs.getDate("datum_zavrsetka_iznajmljivanja").toLocalDate(),
                    rs.getInt("ukupna_cena"),
                    new Korisnik(rs.getLong("sifra_korisnika"))
            );
            Bicikl bicikl = new Bicikl(
                    rs.getLong("sifra_bicikla"),
                    rs.getString("naziv_modela"),
                    rs.getString("naziv_proizvodjaca"),
                    rs.getInt("cena_po_danu"),
                    rs.getBoolean("je_zauzet")
            );
            StavkaIznajmljivanja stavka = new StavkaIznajmljivanja(
                    rs.getLong("sifra_stavke_iznajmljivanja"),
                    iznajmljivanje,
                    rs.getString("stanje"),
                    bicikl
            );
            lista.add(stavka);
        }
        rs.close();
        return lista;
    }

    @Override
    public String getKoloneZaInsert() {
        return " (sifra_iznajmljivanja, stanje, sifra_bicikla) ";
    }

    @Override
    public String getVrednostZaPrimarniKljuc() {
        return " sifra_stavke_iznajmljivanja = " + sifraStavkeIznajmljivanja + " AND sifra_iznajmljivanja = " + iznajmljivanje.getSifraIznajmljivanja();
    }

    @Override
    public String getVrednostiZaInsert() {
        return iznajmljivanje.getSifraIznajmljivanja() + ", '" + stanje + "', " + bicikl.getSifraBicikla();
    }

    @Override
    public String getVrednostiZaUpdate() {
        return " stanje='" + stanje + "', sifra_bicikla=" + bicikl.getSifraBicikla();
    }

    @Override
    public String getUslov() {
        return " ORDER BY si.sifra_stavke_iznajmljivanja ASC";
    }

}

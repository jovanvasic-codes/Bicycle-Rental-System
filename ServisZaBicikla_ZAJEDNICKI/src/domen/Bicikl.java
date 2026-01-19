/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Bicikl extends OpstiDomenskiObjekat {

    private Long sifraBicikla;
    private String nazivModela;
    private String nazivProizvodjaca;
    private int cenaPoDanu;
    private boolean jeZauzet = false;

    public Bicikl() {
    }

    public Bicikl(Long sifraBicikla) {
        this.sifraBicikla = sifraBicikla;
    }

    public Bicikl(Long sifraBicikla, String nazivModela, String nazivProizvodjaca, int cenaPoDanu, boolean jeZauzet) {
        this.sifraBicikla = sifraBicikla;
        this.nazivModela = nazivModela;
        this.nazivProizvodjaca = nazivProizvodjaca;
        this.cenaPoDanu = cenaPoDanu;
        this.jeZauzet = jeZauzet;
    }
    

    public Long getSifraBicikla() {
        return sifraBicikla;
    }

    public void setSifraBicikla(Long sifraBicikla) {
        this.sifraBicikla = sifraBicikla;
    }

    public String getNazivModela() {
        return nazivModela;
    }

    public void setNazivModela(String nazivModela) {
        this.nazivModela = nazivModela;
    }

    public String getNazivProizvodjaca() {
        return nazivProizvodjaca;
    }

    public void setNazivProizvodjaca(String nazivProizvodjaca) {
        this.nazivProizvodjaca = nazivProizvodjaca;
    }

    public int getCenaPoDanu() {
        return cenaPoDanu;
    }

    public void setCenaPoDanu(int cenaPoDanu) {
        this.cenaPoDanu = cenaPoDanu;
    }

    public boolean isJeZauzet() {
        return jeZauzet;
    }

    public void setJeZauzet(boolean jeZauzet) {
        this.jeZauzet = jeZauzet;
    }

    @Override
    public String getNazivTabele() {
        return "bicikl";
    }

    @Override
    public String getAlijas() {
        return " b ";
    }

    @Override
    public String getJoin() {
        return "";
    }

    @Override
    public ArrayList<OpstiDomenskiObjekat> getListuSvih(ResultSet rs) throws SQLException {
        ArrayList<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Bicikl bicikl = new Bicikl(
                    rs.getLong("sifra_bicikla"),
                    rs.getString("naziv_modela"),
                    rs.getString("naziv_proizvodjaca"),
                    rs.getInt("cena_po_danu"),
                    rs.getBoolean("je_zauzet")
            );
            lista.add(bicikl);
        }
        rs.close();
        return lista;
    }

    @Override
    public String getKoloneZaInsert() {
        return " (naziv_modela, naziv_proizvodjaca, cena_po_danu, je_zauzet) ";
    }

    @Override
    public String getVrednostZaPrimarniKljuc() {
        return " sifra_bicikla = " + sifraBicikla;
    }

    @Override
    public String getVrednostiZaInsert() {
        return "'" + nazivModela + "', '" + nazivProizvodjaca + "', " + cenaPoDanu + ", " + jeZauzet;
    }

    @Override
    public String getVrednostiZaUpdate() {
        return " naziv_modela='" + nazivModela + "', naziv_proizvodjaca='" + nazivProizvodjaca + "', cena_po_danu=" + cenaPoDanu + ", je_zauzet=" + jeZauzet;
    }

    @Override
    public String getUslov() {
        return " ORDER BY b.naziv_modela ASC";
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 11 * hash + Objects.hashCode(this.sifraBicikla);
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
        final Bicikl other = (Bicikl) obj;
        return Objects.equals(this.sifraBicikla, other.sifraBicikla);
    }
    
}


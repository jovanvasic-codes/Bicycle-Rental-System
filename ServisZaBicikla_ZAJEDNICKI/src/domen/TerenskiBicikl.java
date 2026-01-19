/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TerenskiBicikl extends OpstiDomenskiObjekat {

    private Bicikl bicikl;
    private String tipGuma;
    private String tipAmortizera;

    public TerenskiBicikl() {
    }

    public TerenskiBicikl(Bicikl bicikl, String tipGuma, String tipAmortizera) {
        this.bicikl = bicikl;
        this.tipGuma = tipGuma;
        this.tipAmortizera = tipAmortizera;
    }

    public Bicikl getBicikl() {
        return bicikl;
    }

    public void setBicikl(Bicikl bicikl) {
        this.bicikl = bicikl;
    }

    public String getTipGuma() {
        return tipGuma;
    }

    public void setTipGuma(String tipGuma) {
        this.tipGuma = tipGuma;
    }

    public String getTipAmortizera() {
        return tipAmortizera;
    }

    public void setTipAmortizera(String tipAmortizera) {
        this.tipAmortizera = tipAmortizera;
    }

    @Override
    public String getNazivTabele() {
        return "terenski_bicikl";
    }

    @Override
    public String getAlijas() {
        return " tb ";
    }

    @Override
    public String getJoin() {
        return " JOIN bicikl b ON (tb.sifra_bicikla = b.sifra_bicikla) ";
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

            TerenskiBicikl terenskiBicikl = new TerenskiBicikl(
                    bicikl,
                    rs.getString("tip_guma"),
                    rs.getString("tip_amortizera")
            );
            lista.add(terenskiBicikl);
        }
        rs.close();
        return lista;
    }

    @Override
    public String getKoloneZaInsert() {
        return " (sifra_bicikla, tip_guma, tip_amortizera) ";
    }

    @Override
    public String getVrednostZaPrimarniKljuc() {
        return " sifra_bicikla = " + bicikl.getSifraBicikla();
    }

    @Override
    public String getVrednostiZaInsert() {
        return bicikl.getSifraBicikla() + ", '" + tipGuma + "', '" + tipAmortizera + "'";
    }

    @Override
    public String getVrednostiZaUpdate() {
        return " tip_guma='" + tipGuma + "', tip_amortizera='" + tipAmortizera + "' ";
    }

    @Override
    public String getUslov() {
        return " ORDER BY tb.tip_guma ASC";
    }

}

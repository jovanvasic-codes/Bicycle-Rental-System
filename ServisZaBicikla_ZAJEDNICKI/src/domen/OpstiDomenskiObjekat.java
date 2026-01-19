/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public abstract class OpstiDomenskiObjekat implements Serializable {

    public abstract String getNazivTabele();

    public abstract String getAlijas();

    public abstract String getJoin();

    public abstract ArrayList<OpstiDomenskiObjekat> getListuSvih(ResultSet rs) throws SQLException;

    public abstract String getKoloneZaInsert();

    public abstract String getVrednostZaPrimarniKljuc();

    public abstract String getVrednostiZaInsert();

    public abstract String getVrednostiZaUpdate();

    public abstract String getUslov();

}

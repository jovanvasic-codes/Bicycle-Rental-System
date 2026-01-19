/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dbb;

import config.Config;
import domen.TerenskiBicikl;
import domen.Korisnik;
import domen.Bicikl;
import domen.KorisnikAplikacije;
import domen.OpstiDomenskiObjekat;
import domen.StavkaIznajmljivanja;
import domen.Iznajmljivanje;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lav
 */
public class DBBroker {

    private static DBBroker instanca;
    private Connection connection;

    private DBBroker() {
    }

    public static DBBroker getInstanca() {
        if (instanca == null) {
            instanca = new DBBroker();
        }
        return instanca;
    }

    public boolean uspostaviKonekciju() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drajver ucitan!");
            String url = Config.getInstanca().getDbUrl();
            String username = Config.getInstanca().getUsername();
            String password = Config.getInstanca().getPassword();
            connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
            System.out.println("Povezivanje sa bazom je uspelo!");
            return true;
        } catch (ClassNotFoundException ex) {
            System.out.println("Drajver nije nadjen!");
            return false;
        } catch (SQLException ex) {
            System.out.println("Nije uspelo konektovanje sa bazom!");
            return false;
        }

    }

    public void zatvoriKonekciju() {

        try {
            connection.close();
            System.out.println("Konekcija je zatvorena!");
        } catch (SQLException ex) {
            System.out.println("Konekcija ne moze da se zatvori!");
        }

    }

    public void commit() {

        try {
            connection.commit();
            System.out.println("Commit je izvrsen!");
        } catch (SQLException ex) {
            System.out.println("Commit ne moze da se izvrsi!");
        }

    }

    public void rollback() {

        try {
            connection.rollback();
            System.out.println("Rollback je izvrsen!");
        } catch (SQLException ex) {
            System.out.println("Rollback ne moze da se izvrsi!");
        }

    }

    
     public ArrayList<OpstiDomenskiObjekat> select(OpstiDomenskiObjekat o) throws SQLException {
        String query = "SELECT * FROM " + o.getNazivTabele() + o.getAlijas() + " " + o.getJoin() + " " + o.getUslov();
        System.out.println(query);
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(query);
        return o.getListuSvih(rs);
    }

    public PreparedStatement insert(OpstiDomenskiObjekat o) throws SQLException {
        String query = "INSERT INTO " + o.getNazivTabele() + " " + o.getKoloneZaInsert() + " VALUES(" + o.getVrednostiZaInsert() + ")";
        System.out.println(query);
        PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        int i = ps.executeUpdate();
        return ps;
    }

    public boolean update(OpstiDomenskiObjekat o) throws SQLException {
        String query = "UPDATE " + o.getNazivTabele() + " SET " + o.getVrednostiZaUpdate() + " WHERE " + o.getVrednostZaPrimarniKljuc();
        System.out.println(query);
        Statement statement = connection.createStatement();
        int rezultat = statement.executeUpdate(query);
        
        if(rezultat == 0)
            return false;
        
        return true;
    }

    public boolean delete(OpstiDomenskiObjekat o) throws SQLException {
        String query = "DELETE FROM " + o.getNazivTabele() + " WHERE " + o.getVrednostZaPrimarniKljuc();
        System.out.println(query);
        Statement statement = connection.createStatement();
        int rezultat = statement.executeUpdate(query);
        
        if(rezultat == 0)
            return false;
        
        return true;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package liste;

import domen.KorisnikAplikacije;
import java.util.ArrayList;
import java.util.List;


public class ListaPrijavljenih {
    
    private static ListaPrijavljenih instanca;
    private List<KorisnikAplikacije> prijavljeni;

    private ListaPrijavljenih() {
        
        prijavljeni = new ArrayList<>();
    }

    public static ListaPrijavljenih getInstanca() {
        if(instanca == null){
            instanca = new ListaPrijavljenih();
        }
        return instanca;
    }
    
    public void dodaj(KorisnikAplikacije k){
        
        for(KorisnikAplikacije korisnikAplikacije: prijavljeni){
            
            if(korisnikAplikacije.getKorisnickoIme().equals(k.getKorisnickoIme()) && korisnikAplikacije.getLozinka().equals(k.getLozinka()))
                return;
            
        }
        
        prijavljeni.add(k);
        
    }
    
    public void obrisi(KorisnikAplikacije k){
        
        for(KorisnikAplikacije o: prijavljeni){
            
            if(o.getSifraKorisnika() == k.getSifraKorisnika()){
                prijavljeni.remove(o);
                System.out.println("Korisnik je izbrisan iz liste korisnika!");
                return;
            }
            
        }
    }

    public List<KorisnikAplikacije> getPrijavljeni() {
        return prijavljeni;
    }
    
    
}

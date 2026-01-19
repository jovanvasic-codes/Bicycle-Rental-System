package modeli;

import domen.Korisnik;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class PrikazKorisnikaModel extends AbstractTableModel {

    List<Korisnik> korisnici;

    public PrikazKorisnikaModel(List<Korisnik> korisnici) {
        this.korisnici = korisnici;
    }

    @Override
    public int getRowCount() {
        return korisnici.size();
    }

    @Override
    public int getColumnCount() {
        return 3;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Korisnik korisnik = korisnici.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return korisnik.getSifraKorisnika();
            case 1:
                return korisnik.getImeKorisnika();
            case 2:
                return korisnik.getPrezimeKorisnika();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "Šifra korisnika";
            case 1:
                return "Ime korisnika";
            case 2:
                return "Prezime korisnika";
            default:
                return "n/a";
        }
    }

    public void updateTabele(int red) {
        korisnici.remove(red);
        fireTableRowsDeleted(red, red);
    }

}

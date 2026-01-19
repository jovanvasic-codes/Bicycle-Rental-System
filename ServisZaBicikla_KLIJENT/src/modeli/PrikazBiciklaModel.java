package modeli;

import domen.Bicikl;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class PrikazBiciklaModel extends AbstractTableModel {

    List<Bicikl> bicikla;

    public PrikazBiciklaModel(List<Bicikl> bicikla) {
        this.bicikla = bicikla;
    }

    @Override
    public int getRowCount() {
        return bicikla.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Bicikl bicikl = bicikla.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return bicikl.getNazivModela();
            case 1:
                return bicikl.getNazivProizvodjaca();
            case 2:
                return bicikl.getCenaPoDanu();
            case 3:
                return bicikl.isJeZauzet() ? "Da" : "Ne";
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "Naziv modela";
            case 1:
                return "Proizvođač";
            case 2:
                return "Cena po danu";
            case 3:
                return "Zauzet";
            default:
                return "n/a";
        }
    }

    public void updateTabele(int red) {
        bicikla.remove(red);
        fireTableRowsDeleted(red, red);
    }
}

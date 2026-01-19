package modeli;

import domen.Iznajmljivanje;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class NoviModel extends AbstractTableModel {

    List<Iznajmljivanje> iznajmljivanja;

    public NoviModel(List<Iznajmljivanje> iznajmljivanja) {
        this.iznajmljivanja = iznajmljivanja;
    }

    @Override
    public int getRowCount() {
        return iznajmljivanja.size();
    }

    @Override
    public int getColumnCount() {
        return 3;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Iznajmljivanje iznajmljivanje = iznajmljivanja.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return iznajmljivanje.getSifraIznajmljivanja();
            case 1:
                return iznajmljivanje.getUkupnaCena();
            case 2:
                return iznajmljivanje.getDatumPocetkaIznajmljivanja();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "Šifra iznajmljivanja";
            case 1:
                return "Ukupna cena";
            case 2:
                return "Datum početka";
            default:
                return "n/a";
        }
    }

    public void updateTabele(int red) {
        iznajmljivanja.remove(red);
        fireTableRowsDeleted(red, red);
    }
}

package modeli;

import domen.Iznajmljivanje;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class PrikazIznajmljivanjaModel extends AbstractTableModel {

    List<Iznajmljivanje> iznajmljivanja;

    public PrikazIznajmljivanjaModel(List<Iznajmljivanje> iznajmljivanja) {
        this.iznajmljivanja = iznajmljivanja;
    }

    @Override
    public int getRowCount() {
        return iznajmljivanja.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Iznajmljivanje iz = iznajmljivanja.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return iz.getSifraIznajmljivanja();
            case 1:
                return iz.getDatumPocetkaIznajmljivanja();
            case 2:
                return iz.getDatumZavrsetkaIznajmljivanja();
            case 3:
                return iz.getUkupnaCena();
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
                return "Datum početka";
            case 2:
                return "Datum završetka";
            case 3:
                return "Ukupna cena";
            default:
                return "n/a";
        }
    }

    public void updateTabele() {
        fireTableDataChanged();
    }
}

package sistemske_operacije.bicikl;

import dbb.DBBroker;
import domen.Bicikl;
import sistemske_operacije.OpstaSO;
import java.sql.*;


public class SOKreirajBicikl extends OpstaSO {
    
    Bicikl bicikl;
    
    public SOKreirajBicikl(Bicikl bicikl) {
        this.bicikl = bicikl;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        
        PreparedStatement ps = DBBroker.getInstanca().insert(bicikl);
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            bicikl.setSifraBicikla(rs.getLong(1));
        }
    }

    public Bicikl getBicikl() {
        return bicikl;
    }
}

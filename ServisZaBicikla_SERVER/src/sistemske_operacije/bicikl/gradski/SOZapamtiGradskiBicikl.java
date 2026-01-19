package sistemske_operacije.bicikl.gradski;

import dbb.DBBroker;
import domen.GradskiBicikl;
import sistemske_operacije.OpstaSO;


public class SOZapamtiGradskiBicikl extends OpstaSO {

    GradskiBicikl gradskiBicikl;
    boolean uspesno;

    public SOZapamtiGradskiBicikl(GradskiBicikl gradskiBicikl) {
        this.gradskiBicikl = gradskiBicikl;
        uspesno = false;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        uspesno = DBBroker.getInstanca().update(gradskiBicikl);
    }

    public boolean isUspesno() {
        return uspesno;
    }

    public GradskiBicikl getGradskiBicikl() {
        return gradskiBicikl;
    }
}

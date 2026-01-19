package sistemske_operacije.bicikl.gradski;

import dbb.DBBroker;
import domen.GradskiBicikl;
import sistemske_operacije.OpstaSO;


public class SOKreirajGradskiBicikl extends OpstaSO {
    
    GradskiBicikl gradskiBicikl;

    public SOKreirajGradskiBicikl(GradskiBicikl gradskiBicikl) {
        this.gradskiBicikl = gradskiBicikl;
    }

    @Override
    protected void executeSpecificOperation() throws Exception {
        DBBroker.getInstanca().insert(gradskiBicikl);
    }

    public GradskiBicikl getGradskiBicikl() {
        return gradskiBicikl;
    }
}

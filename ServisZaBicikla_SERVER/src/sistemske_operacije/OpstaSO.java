/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemske_operacije;

import dbb.DBBroker;


public abstract class OpstaSO {

    public final void executeOperation() throws Exception {
        try {
            DBBroker.getInstanca().uspostaviKonekciju();
            executeSpecificOperation();
            DBBroker.getInstanca().commit();
            DBBroker.getInstanca().zatvoriKonekciju();
        } catch (Exception e) {
            DBBroker.getInstanca().rollback();
            DBBroker.getInstanca().zatvoriKonekciju();
        }
    }

    protected abstract void executeSpecificOperation() throws Exception;

}

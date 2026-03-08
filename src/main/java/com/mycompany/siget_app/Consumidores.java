package com.mycompany.siget_app;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime
 */
public class Consumidores implements Runnable {

    private String nombreModulo;
    private Búfer bufer;

    public Consumidores(String nombreModulo, Búfer bufer) {
        this.nombreModulo = nombreModulo;
        this.bufer = bufer;
    }

    @Override
    public void run() {
        for (int i = 0; i <= 9; i++) {
            try {
                Datos datos = bufer.tomar();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    Logger.getLogger(Consumidores.class.getName()).log(Level.SEVERE, null, ex);
                }
                System.out.println("Modulo " + nombreModulo + " consumio: " + datos);
            } catch (InterruptedException ex) {
                Logger.getLogger(Consumidores.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}

package com.mycompany.siget_app;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime
 */
public class Productores implements Runnable{
    
    private String tipoSensor;
    private Búfer bufer;

    public Productores(String tipoSensor, Búfer bufer) {
        this.tipoSensor = tipoSensor;
        this.bufer = bufer;
    }  

    @Override
    public void run() {
        for (int i = 0; i <= 5; i++) {
            try {
                Datos.EstadoSemaforo[] estados = Datos.EstadoSemaforo.values();
                Datos.EstadoSemaforo estadoAleatorio = estados[new Random().nextInt(estados.length)];
                
               
                Datos.NivelCongestion nivelAleatorio;
                
                int vehiculosAleatorio = new Random().nextInt(100);
                
                if(vehiculosAleatorio <= 30){
                  nivelAleatorio = Datos.NivelCongestion.BAJA;
                }
                
                else if(vehiculosAleatorio >30 && vehiculosAleatorio <=60){
                  nivelAleatorio = Datos.NivelCongestion.NORMAL;
                }
                
                else{
                  nivelAleatorio = Datos.NivelCongestion.ALTA;
                }
                
                Datos datos = new Datos(vehiculosAleatorio, estadoAleatorio, nivelAleatorio);
                bufer.agregar(datos);
                System.out.println("Sensor " + tipoSensor + " generó: " + datos);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } catch (InterruptedException ex) {
                Logger.getLogger(Productores.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

    }

}

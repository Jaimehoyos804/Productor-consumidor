package com.mycompany.siget_app;

/**
 *
 * @author Jaime
 */
public class SIGET_APP {

    public static void main(String[] args) throws InterruptedException {
        Búfer bufer = new Búfer();
        
        Productores productoresOne = new Productores("Sensor-Autopista-Norte", bufer);
        Productores productoresTwo = new Productores("Sensor-Avenida-Oriental", bufer);
        Productores productoresThree = new Productores("Sensor-Circular", bufer);
        Productores productoresFour = new Productores("Sensor-Poblado", bufer);
        Productores productoresFive = new Productores("Sensor-Envigado", bufer);
        
        Consumidores consumidoresOne = new Consumidores("Analisis-Central", bufer);
        Consumidores consumidoresTwo = new Consumidores("Analisis-Secundario", bufer);
        Consumidores consumidoresThree = new Consumidores("Analisis-Emergencias", bufer);
        
        Thread hiloOne = new Thread(productoresOne);
        Thread hiloTwo = new Thread(productoresTwo);
        Thread hiloThree = new Thread(productoresThree);
        Thread hiloFour = new Thread(productoresFour);
        Thread hiloFive = new Thread(productoresFive);
        
        Thread hiloSix = new Thread(consumidoresOne);
        Thread hiloSeven = new Thread(consumidoresTwo);
        Thread hiloEigth = new Thread(consumidoresThree);
       
        hiloOne.start();
        hiloTwo.start();
        hiloThree.start();
        hiloFour.start();
        hiloFive.start();
        hiloSix.start();
        hiloSeven.start();
        hiloEigth.start();        
        
        hiloOne.join();
        hiloTwo.join();
        hiloThree.join();
        hiloFour.join();
        hiloFive.join();
        hiloSix.join();
        hiloSeven.join();
        hiloEigth.join();
        
        System.out.println("Sincronizacion Exitosa");
        
    }
}

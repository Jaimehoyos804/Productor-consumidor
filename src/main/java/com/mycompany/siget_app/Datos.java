package com.mycompany.siget_app;

/**
 *
 * @author Jaime
 */
public class Datos {

    int numero_vehiculo;
    EstadoSemaforo estadoSemafro;
    NivelCongestion nivelCongestion;

    public enum EstadoSemaforo {
        VERDE,
        AMARILLO,
        ROJO
    }

    public enum NivelCongestion {
        NORMAL,
        BAJA,
        ALTA
    }

    public Datos(int numero_vehiculo, EstadoSemaforo estadoSemafro, NivelCongestion nivelCongestion) {
        this.numero_vehiculo = numero_vehiculo;
        this.estadoSemafro = estadoSemafro;
        this.nivelCongestion = nivelCongestion;
    }

    public int getNumero_vehiculo() {
        return numero_vehiculo;
    }

    public void setNumero_vehiculo(int numero_vehiculo) {
        this.numero_vehiculo = numero_vehiculo;
    }
    
    

    @Override
    public String toString() {
        return "Datos{" + "numero_vehiculo=" + numero_vehiculo
                + ", estadoSemafro=" + estadoSemafro
                + ", nivelCongestion=" + nivelCongestion + '}';
    }

}

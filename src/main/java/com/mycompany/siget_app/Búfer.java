package com.mycompany.siget_app;

import java.util.LinkedList;

/**
 *
 * @author Jaime
 */
public class Búfer {

    private static final int CAPACIDAD = 9;

    private LinkedList<Datos> lista = new LinkedList<>();

    public synchronized void agregar(Datos datos) throws InterruptedException {
        
        while (lista.size() == CAPACIDAD) {
            System.out.println("Buffer lleno");
            wait();
        }
        lista.add(datos);
        notifyAll();

    }

    public synchronized Datos tomar() throws InterruptedException {
        while (lista.isEmpty()) {
            System.out.println("Buffer vacio");
            wait();
        }
        Datos dato = lista.removeFirst();
        notifyAll();
        return dato;

    }

}

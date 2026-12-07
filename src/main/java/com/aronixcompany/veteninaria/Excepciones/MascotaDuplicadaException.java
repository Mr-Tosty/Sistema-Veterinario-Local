package com.aronixcompany.veteninaria.Excepciones;

/**
 * Clase que funciona como herencia de Excepcion de las mascotas duplicada
 */
public class MascotaDuplicadaException extends Exception {

    /**
     * Error si no encuentra el propietario
     * @param mensaje mensaje a imprimir
     */
    public MascotaDuplicadaException(String mensaje) {
        super(mensaje);
    }

}
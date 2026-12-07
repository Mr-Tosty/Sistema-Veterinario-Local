package com.aronixcompany.veteninaria.Excepciones;

/**
 * Clase que funciona como Excepcion a un propietario no encontrado
 */
public class PropietarioNoEncontradoException extends Exception {

    /**
     * Error si no encuentra el propietario
     * @param mensaje mensaje a imprimir
     */
    public PropietarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }

}
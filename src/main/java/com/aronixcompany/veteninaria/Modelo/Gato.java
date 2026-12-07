package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que se encarga de gestionar transportar los datos de la mascota de los gatos
 */
public class Gato extends Mascota {

    private final boolean esIndependiente;

    /**
     * Constructor para iniciar el objeto de gato
     * @param nombre recibe su nombre
     * @param edad recibe su edad
     * @param peso recibe su peso
     * @param raza recibe su raza
     * @param propietario recibe el objeto propietario
     * @param esIndependiente recibe boleano si esta es hogareño o no
     */
    public Gato(String nombre, int edad, double peso, String raza, Propietario propietario, boolean esIndependiente) {
        super(nombre, edad, peso, "Gato", raza, propietario);
        this.esIndependiente = esIndependiente;
    }

    /**
     * Funcion para obtener la informacion del gato
     * @return Devuelve la informacion de la mascota
     */
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " | Atributo Gato [Es Hogareño/Independiente: " + (esIndependiente ? "Sí" : "No") + "]";
    }

}
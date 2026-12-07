package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que se encarga de transportar la información de las mascotas de las aves
 */
public class Ave extends Mascota {

    private final boolean canta;

    /**
     * Constructor para iniciar el objeto de la ave
     * @param nombre recibe el nombre
     * @param edad recibe su edad
     * @param peso recibe su peso
     * @param raza recibe su raza
     * @param propietario recibe el objeto del propietario 
     * @param canta recibe boleano si puede cantar
     */
    public Ave(String nombre, int edad, double peso, String raza, Propietario propietario, boolean canta) {
        super(nombre, edad, peso, "Ave", raza, propietario);
        this.canta = canta;
    }

    /**
     * Funcion para obtener la informacion
     * @return devueve la informacion de la mascota
     */
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " | Atributo Ave [Canta: " + (canta ? "Sí" : "No") + "]";
    }

}
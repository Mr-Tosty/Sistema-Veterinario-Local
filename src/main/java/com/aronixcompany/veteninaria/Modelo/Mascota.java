package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que se encarga de gestionar las mascotas de forma general para el Perro
 */
public class Mascota extends Animal {

    private final String especie;
    private final String raza;
    private final Propietario propietario;

    /**
     * Constructor para crear el objeto de mascota
     * @param nombre recibe su nombre
     * @param edad recibe la edad 
     * @param peso recibe el peso
     * @param especie recibe su tipo de especie
     * @param raza recibe su raza
     * @param propietario recibe el objeto propietario
     */
    public Mascota(String nombre, int edad, double peso, String especie, String raza, Propietario propietario) {
        super(nombre, edad, peso);
        this.especie = especie;
        this.raza = raza;
        this.propietario = propietario;
    }

    /**
     * Funcion para obtener la especie
     * @return devuelve la especie de la mascota
     */
    public String getEspecie() {
        return especie;
    }

    /**
     * Funcion para obtner su raza
     * @return devuelve la nueva raza para mascota
     */
    public String getRaza() {
        return raza;
    }

    /**
     * Funcion para obtener su propietario
     * @return devuelve el propietario de la mascota
    */
    public Propietario getPropietario() {
        return propietario;
    }

    /**
     * Funcion para obtener la información de la mascota
     * @return devuelve los datos de su información formato: Especie, Raza propietaria
     */
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + ", Especie: " + especie + ", Raza: " + raza + " -> [" + propietario.mostrarInformacion() + "]";
    }

}
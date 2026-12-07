package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase base donde funciona como plantilla de las mascotas
 */
public class Animal {
    
    /**
     * Nombre del animal
     */
    protected String nombre;
    
    /**
     * Edad del animal
     */
    protected int edad;
    
    /**
     * Peso de la mascota
     */
    protected double peso;

    /**
     * Constructor para guardar los datos
     * @param nombre recibe su nombre
     * @param edad recibe su edad
     * @param peso recibe su peso
     */
    public Animal(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    /**
     * Funcion que obtiene el nombre de la mascota
     * @return devuelve su nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Funcion para obtener su edad
     * @return devuelde la edad de la mascota
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Funcion para obtener su peso
     * @return devuelve el peso del animal
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Funcion para obtener su información
     * @return devuelve la información del animal formato: Nombre, Edad, Peso Kg
     */
    public String mostrarInformacion() {
        return "Nombre: " + nombre + ", Edad: " + edad + " años, Peso: " + peso + " kg";
    }

}
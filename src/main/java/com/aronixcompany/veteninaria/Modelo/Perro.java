package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que recibe y procesa la información de la mascota
 */
public class Perro extends Mascota {

    private final String nivelLadrido;

    /**
     * Constructor para crear el objeto perro
     * @param nombre recibe el nombre
     * @param edad recibe la edad
     * @param peso recibe su peso
     * @param raza recibe su raza
     * @param propietario recibe el objeto propietario
     * @param nivelLadrito recive su nivel de ladrido
     */
    public Perro(String nombre, int edad, double peso, String raza, Propietario propietario, String nivelLadrito) {
        super(nombre, edad, peso, "Perro", raza, propietario);
        this.nivelLadrido = nivelLadrito;
    }

    /**
     * Funcion para mostrar la información del perro
     * @return devuelve los datos de su información formato [Intensidad Ladrido: nivel]
     */
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " | Atributo Perro [Intensidad Ladrido: " + nivelLadrido + "]";
    }

}
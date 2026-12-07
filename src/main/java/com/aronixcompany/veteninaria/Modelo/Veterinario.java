package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que se especializa en la gestion de los veterinarios del personal
 * @param nombre            recibe el nombre del veterinario
 * @param especialidad      recibe su especialidad
 * @param cedulaProfesional recibe su cedula
 * @param telefono          recibe su numero de contacto
 */
public record Veterinario(String nombre, String especialidad, String cedulaProfesional, String telefono) {

    /**
     * Funcion para obtener el nombre
     *
     * @return devuelve el nombre del verterinario
     */
    @Override
    public String nombre() {
        return nombre;
    }

    /**
     * Funcion para obtener la especialidad
     *
     * @return devuelve la especialidad del veterinario
     */
    @Override
    public String especialidad() {
        return especialidad;
    }

    /**
     * Funcion para obtener su cedula
     *
     * @return devuelve la cedula del veterinario
     */
    @Override
    public String cedulaProfesional() {
        return cedulaProfesional;
    }

    /**
     * Funcion para obtener su numero
     *
     * @return devuelve el número de contacto del veterinario
     */
    @Override
    public String telefono() {
        return telefono;
    }

}
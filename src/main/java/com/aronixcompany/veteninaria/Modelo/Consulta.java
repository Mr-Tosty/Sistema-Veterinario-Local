package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que se encarga de gestionar y transportar los datos de la consulta
 * @param mascota      recibe la mascota
 * @param veterinarian recibe su veterinaria
 * @param diagnostico  recibe el diagnostico
 * @param tratamiento  recibe su tratamiento
 * @param costo        recibe su costo
 * @param fecha Formato de AAAA-MM-DD
 */
public record Consulta(Mascota mascota, Veterinario veterinarian, String fecha, String diagnostico,
                       Tratamiento tratamiento, double costo) {

    /**
     * Funcion para obtener la mascota
     *
     * @return devuelve la mascota de la consulta
     */
    @Override
    public Mascota mascota() {
        return mascota;
    }

    /**
     * Funcion para obtener su veterinario
     *
     * @return devuelve el veterinario de la consulta
     */
    public Veterinario getVeterinario() {
        return veterinarian;
    }

    /**
     * Funcion para obtener la fecha
     *
     * @return recibe la fecha de la consulta
     */
    @Override
    public String fecha() {
        return fecha;
    }

    /**
     * Funcion para obtener su diagnostico
     *
     * @return devuelve el diagnostico de la consulta
     */
    @Override
    public String diagnostico() {
        return diagnostico;
    }

    /**
     * Funcion para devolver su tratamiento
     *
     * @return devuelve el tratamiento de la consulta
     */
    @Override
    public Tratamiento tratamiento() {
        return tratamiento;
    }

    /**
     * Funcion para recibirr el costo
     *
     * @return devuelve el costo de la consulta
     */
    @Override
    public double costo() {
        return costo;
    }

}
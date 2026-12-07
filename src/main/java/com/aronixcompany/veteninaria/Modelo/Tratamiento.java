package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que guarda y gestiona la información de los tratamientos
 * @param medicamento   recibe el nombre del tratamiento
 * @param dosis         recibe los datos de su dosis
 * @param duracion      recibe el tiempo de su curacion
 * @param observaciones recibe sus observaciones
 */
public record Tratamiento(String medicamento, String dosis, String duracion, String observaciones) {

    /**
     * Funcion para obtener los medicamentos
     *
     * @return devuelve sus meditamentos de su tratamiento
     */
    @Override
    public String medicamento() {
        return medicamento;
    }

    /**
     * Funcion para obtener su dosis
     *
     * @return devuelve su dosis de su tratamiento
     */
    @Override
    public String dosis() {
        return dosis;
    }

    /**
     * Funcion para obtener la duracion del trratamiento
     *
     * @return devuelve la duracion de su tratamiento
     */
    @Override
    public String duracion() {
        return duracion;
    }

    /**
     * Metodo para obtener sus observaciones
     *
     * @return devuelve sus observaciones de su tratamiento
     */
    @Override
    public String observaciones() {
        return observaciones;
    }

    /**
     * Devuelve de formato String en donde se convierte en datos para ser guardado en texto
     *
     * @return Devuelve con formato medicamento (Dosis ,Duracion)
     */
    @Override
    public String toString() {
        return medicamento + " (Dosis: " + dosis + ", Duración: " + duracion + ")";
    }

}
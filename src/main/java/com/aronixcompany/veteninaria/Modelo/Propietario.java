package com.aronixcompany.veteninaria.Modelo;

/**
 * Clase que se encarga y gestionar los datos del propietario de manera sensilla
 * @param nombre            recibe el nombre
 * @param telefono          recibe su numero de contacto
 * @param direccion         recibe la direccion
 * @param correoElectronico recibe su direccion de correo
 */
public record Propietario(String nombre, String telefono, String direccion, String correoElectronico) {

    /**
     * Funcion para obtener su nombre del propietario
     *
     * @return devuelve el nombre del propietario
     */
    @Override
    public String nombre() {
        return nombre;
    }

    /**
     * Funcion para obtener el numero de contacto del telefono
     *
     * @return devuelve el telefono del propetiario
     */
    @Override
    public String telefono() {
        return telefono;
    }

    /**
     * Funcion para obtener la direccion
     *
     * @return devuelve la direccion del propietario
     */
    @Override
    public String direccion() {
        return direccion;
    }

    /**
     * Funcion para obtener su coreo electronico
     *
     * @return devuelve el correo del propietario
     */
    @Override
    public String correoElectronico() {
        return correoElectronico;
    }

    /**
     * Funcion para mostrar la información del propietario
     *
     * @return devuelve la informacion en formato Propietario, Telefono, Email
     */
    public String mostrarInformacion() {
        return "Propietario: " + nombre + " | Tel: " + telefono + " | Email: " + correoElectronico;
    }

}
package com.aronixcompany.veteninaria.Controlador;

import com.aronixcompany.veteninaria.Excepciones.MascotaDuplicadaException;
import com.aronixcompany.veteninaria.Excepciones.PropietarioNoEncontradoException;
import com.aronixcompany.veteninaria.Modelo.Ave;
import com.aronixcompany.veteninaria.Modelo.Consulta;
import com.aronixcompany.veteninaria.Modelo.Gato;
import com.aronixcompany.veteninaria.Modelo.Mascota;
import com.aronixcompany.veteninaria.Modelo.Perro;
import com.aronixcompany.veteninaria.Modelo.Propietario;
import com.aronixcompany.veteninaria.Modelo.Tratamiento;
import com.aronixcompany.veteninaria.Modelo.Veterinario;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Clase que funciona como la cabeza principal en gestionar, cargar, mover los datos
 */
public class Veterinaria {

    private final List<Propietario> listaPropietarios = new ArrayList<>();
    private final List<Mascota> listaMascotas = new ArrayList<>();
    private final List<Veterinario> listaVeterinarios = new ArrayList<>();
    private final List<Consulta> listaConsultas = new ArrayList<>();

    /**
     * Metodo para agregar nuevos propietarios
     * @param p recibe el propietario para guardar
     * @throws IllegalArgumentException Lanza excepcion si el propietario ya
     * existe con el mismo número
     */
    public void agregarPropietario(Propietario p) throws IllegalArgumentException {
        validarCamposObligatorios(p.nombre(), p.telefono(), p.direccion(), p.correoElectronico());
        for (var prop : listaPropietarios) {
            if (prop.telefono().equals(p.telefono())) {
                throw new IllegalArgumentException("Error: Ya existe un propietario con el mismo número telefónico.");
            }
        }
        listaPropietarios.add(p);
    }

    /**
     * Metodo para asignar a la mascota
     * @param m recibe la mascota para agregar
     * @throws MascotaDuplicadaException aroja error si la mascota la edad es
     * negativa, peso negativo, porpietario unico o no tiene asignado a un
     * propietario
     */
    public void agregarMascota(Mascota m) throws MascotaDuplicadaException, IllegalArgumentException {
        validarCamposObligatorios(m.getNombre(), m.getEspecie(), m.getRaza());
        if (m.getEdad() < 0) {
            throw new IllegalArgumentException("La edad no puede ser un número negativo.");
        }
        if (m.getPeso() <= 0) {
            throw new IllegalArgumentException("El peso debe ser una cantidad estrictamente mayor a cero.");
        }
        if (m.getPropietario() == null) {
            throw new NullPointerException("Debe asignar un propietario válido a la mascota.");
        }

        for (var masc : listaMascotas) {
            if (masc.getNombre().equalsIgnoreCase(m.getNombre())
                    && masc.getPropietario().telefono().equals(m.getPropietario().telefono())) {
                throw new MascotaDuplicadaException("Esta mascota ya se encuentra registrada para este propietario.");
            }
        }
        listaMascotas.add(m);
    }

    /**
     * Metodo para agregar un vetenirario
     * @param v recibe el venerirario nuevo
     * @throws IllegalArgumentException Arroja error si no se cumple los datos requeridos
     */
    public void agregarVeterinario(Veterinario v) throws IllegalArgumentException {
        validarCamposObligatorios(v.nombre(), v.especialidad(), v.cedulaProfesional());
        listaVeterinarios.add(v);
    }

    /**
     * Metodo para registrar una consulta
     * @param c recibe la consulta para registrar
     * @throws IllegalArgumentException Arroja error si el nombre, veterinarian
     * cumple sus campos
     */
    public void registrarConsulta(Consulta c) throws IllegalArgumentException {
        if (c.mascota() == null) {
            throw new NullPointerException("No se puede registrar una consulta sin seleccionar una mascota.");
        }
        if (c.getVeterinario() == null) {
            throw new NullPointerException("Se requiere asociar un veterinario a la consulta.");
        }
        if (c.costo() <= 0) {
            throw new IllegalArgumentException("El costo de la consulta debe ser estrictamente mayor a cero.");
        }
        validarCamposObligatorios(c.fecha(), c.diagnostico());

        listaConsultas.add(c);
    }

    private void validarCamposObligatorios(String... campos) {
        for (String campo : campos) {
            if (campo == null || campo.isBlank()) {
                throw new IllegalArgumentException("Todos los campos obligatorios deben ser llenados.");
            }
        }
    }

    /**
     * Funcion para buscar el propietario por telefono
     * @param telefono recibe su numero de elefono
     * @return devuelve el propietario encontrado
     * @throws PropietarioNoEncontradoException Arroja erroor si no se a encontrado
     * su propietario por telefono
     */
    public Propietario buscarPropietarioPorTelefono(String telefono) throws PropietarioNoEncontradoException {
        return listaPropietarios.stream()
                .filter(p -> p.telefono().equals(telefono))
                .findFirst()
                .orElseThrow(() -> new PropietarioNoEncontradoException("No existe un propietario asociado al teléfono: " + telefono));
    }

    /**
     * Funcion para obtener el veterinario
     * @param nombreVet obtiene el veterinario
     * @return devuelve la agenda
     */
    public List<Consulta> obtenerAgendaVeterinario(String nombreVet) {
        return listaConsultas.stream()
                .filter(c -> c.getVeterinario().nombre().equalsIgnoreCase(nombreVet))
                .toList();
    }

    /**
     * Funcion para obtener los reportes del vetenirario
     * @return devuelve sus estadisticaas e informes
     */
    public String generarReportesYEstadisticas() {
        if (listaConsultas.isEmpty() && listaMascotas.isEmpty()) {
            return "No hay datos suficientes registrados para calcular estadísticas globales.";
        }

        long totalMascotas = listaMascotas.size();
        long totalConsultas = listaConsultas.size();

        double costoPromedio = listaConsultas.stream().mapToDouble(Consulta::costo).average().orElse(0.0);
        double totalIngresos = listaConsultas.stream().mapToDouble(Consulta::costo).sum();
        double promedioEdad = listaMascotas.stream().mapToInt(Mascota::getEdad).average().orElse(0.0);

        long perros = listaMascotas.stream().filter(Perro.class::isInstance).count();
        long gatos = listaMascotas.stream().filter(Gato.class::isInstance).count();
        long aves = listaMascotas.stream().filter(Ave.class::isInstance).count();

        String topVeterinario = listaConsultas.stream()
                .collect(Collectors.groupingBy(c -> c.getVeterinario().nombre(), Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("N/A");

        String topEspecie = listaMascotas.stream()
                .collect(Collectors.groupingBy(Mascota::getEspecie, Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("N/A");

        String topPropietario = listaMascotas.stream()
                .collect(Collectors.groupingBy(m -> m.getPropietario().nombre(), Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("N/A");

        return """
        ==================================================
                  REPORTES Y ESTADÍSTICAS GENERALES      \s
        ==================================================
        * Cantidad Total de Mascotas: %d
        * Número de Consultas Realizadas: %d
        * Veterinario con mayor volumen de consultas: %s
        * Especie con mayor número de pacientes: %s
        * Cliente con más mascotas registradas: %s
        --------------------------------------------------
        * Costo promedio por consulta médica: $%.3f
        * Total global de ingresos percibidos: $%.2f
        * Edad promedio de las mascotas activas: %.1f años
        --------------------------------------------------
        * Desglose - Perros: %d | Gatos: %d | Aves: %d
        ==================================================
       \s""".formatted(totalMascotas, totalConsultas, topVeterinario, topEspecie, topPropietario,
                costoPromedio, totalIngresos, promedioEdad, perros, gatos, aves);
    }

    /**
     * Metodo par aguardar los archivos
     * @throws IOException Arroja error si no se guardo correctamente los datos
     */
    public void guardarDatosEnArchivo() throws IOException {
        try (var writer = new BufferedWriter(new FileWriter("datos_veterinaria.txt"))) {
            
            writer.write("[PROPIETARIOS]\n");
            for (var p : listaPropietarios) {
                writer.write(p.nombre() + "," + p.telefono() + "," + p.direccion() + "," + p.correoElectronico() + "\n");
            }
            
            writer.write("[MASCOTAS]\n");
            for (var m : listaMascotas) {
                writer.write(m.getNombre() + "," + m.getEdad() + "," + m.getPeso() + "," + m.getEspecie() + "," + m.getRaza() + "," + m.getPropietario().telefono() + "\n");
            }
            
            writer.write("[VETERINARIOS]\n");
            for (var v : listaVeterinarios) {
                writer.write(v.nombre() + "," + v.especialidad() + "," + v.cedulaProfesional() + "," + v.telefono() + "\n");
            }
            
            writer.write("[CONSULTAS]\n");
            for (var c : listaConsultas) {
                var t = c.tratamiento();
                
                writer.write(c.mascota().getNombre() + "," + c.mascota().getPropietario().telefono() + "," +
                             c.getVeterinario().nombre() + "," + c.fecha() + "," + c.diagnostico() + "," +
                             t.medicamento() + ";" + t.dosis() + ";" + t.duracion() + ";" + t.observaciones() + "," +
                             c.costo() + "\n");
            }
        }
    }

    /**
     * Metodo para cargar los datos
     * @throws IOException Arroja error si no cargo los datoss
     * @throws PropietarioNoEncontradoException Arroja error si el propietario no está
     * @throws MascotaDuplicadaException Arroja error si la mascota está duplicada
     */
    public void cargarLeerDatos() throws IOException, PropietarioNoEncontradoException, MascotaDuplicadaException {
        var path = Path.of("datos_veterinaria.txt");
        if (!Files.exists(path)) return;

        try (var reader = Files.newBufferedReader(path)) {
            String linea;
            String seccionActual = "";

            while ((linea = reader.readLine()) != null) {
                if (linea.isBlank()) continue;
                if (linea.startsWith("[")) {
                    seccionActual = linea.trim();
                    continue;
                }

                var tokens = linea.split(",");
                switch (seccionActual) {
                    case "[PROPIETARIOS]" -> procesarPropietario(tokens);
                    case "[MASCOTAS]" -> procesarMascota(tokens);
                    case "[VETERINARIOS]" -> procesarVeterinario(tokens);
                    case "[CONSULTAS]" -> procesarConsulta(tokens);
                    default -> throw new IllegalStateException("Sección inesperada: " + seccionActual);
                }
            }
        }
    }

    private void procesarPropietario(String[] tokens) {
        if (tokens.length < 4) return;
        boolean existe = listaPropietarios.stream().anyMatch(p -> p.telefono().equals(tokens[1]));
        if (!existe) {
            agregarPropietario(new Propietario(tokens[0], tokens[1], tokens[2], tokens[3]));
        }
    }

    private void procesarMascota(String[] tokens) throws PropietarioNoEncontradoException, MascotaDuplicadaException {
        if (tokens.length < 6) return;
        boolean existe = listaMascotas.stream().anyMatch(m ->
                m.getNombre().equalsIgnoreCase(tokens[0]) && m.getPropietario().telefono().equals(tokens[5]));
        if (existe) return;

        var prop = buscarPropietarioPorTelefono(tokens[5]);
        int edad = Integer.parseInt(tokens[1]);
        double peso = Double.parseDouble(tokens[2]);

        Mascota mascota = switch (tokens[3].toLowerCase()) {
            case "perro" -> new Perro(tokens[0], edad, peso, tokens[4], prop, "Moderado");
            case "gato" -> new Gato(tokens[0], edad, peso, tokens[4], prop, true);
            case "ave" -> new Ave(tokens[0], edad, peso, tokens[4], prop, true);
            default -> new Mascota(tokens[0], edad, peso, tokens[3], tokens[4], prop);
        };
        agregarMascota(mascota);
    }

    private void procesarVeterinario(String[] tokens) {
        if (tokens.length < 4) return;
        boolean existe = listaVeterinarios.stream().anyMatch(v -> v.nombre().equalsIgnoreCase(tokens[0]));
        if (!existe) {
            agregarVeterinario(new Veterinario(tokens[0], tokens[1], tokens[2], tokens[3]));
        }
    }

    private void procesarConsulta(String[] tokens) {
        if (tokens.length < 7) return;

        var mascotaOpt = listaMascotas.stream()
                .filter(m -> m.getNombre().equalsIgnoreCase(tokens[0]) && m.getPropietario().telefono().equals(tokens[1]))
                .findFirst();

        var vetOpt = listaVeterinarios.stream()
                .filter(v -> v.nombre().equalsIgnoreCase(tokens[2]))
                .findFirst();

        if (mascotaOpt.isEmpty() || vetOpt.isEmpty()) return;

        boolean existeConsulta = listaConsultas.stream().anyMatch(c ->
                c.fecha().equals(tokens[3]) &&
                        c.mascota().getNombre().equalsIgnoreCase(tokens[0]) &&
                        c.getVeterinario().nombre().equalsIgnoreCase(tokens[2]));

        if (!existeConsulta) {
            var tTokens = tokens[5].split(";");
            var obs = (tTokens.length > 3) ? tTokens[3] : "";
            var tratamiento = new Tratamiento(tTokens[0], tTokens[1], tTokens[2], obs);
            registrarConsulta(new Consulta(mascotaOpt.get(), vetOpt.get(), tokens[3], tokens[4], tratamiento, Double.parseDouble(tokens[6])));
        }
    }

    /**
     * Funcion para obtener la lista de propietarios
     * @return devuelve la lista
     */
    public List<Propietario> getListaPropietarios() {
        return listaPropietarios;
    }

    /**
     * Funcion para obtener la lista de las mascotas
     * @return devuelve la lista
     */
    public List<Mascota> getListaMascotas() {
        return listaMascotas;
    }

    /**
     * Funcion para obtener la lista de vetenirarios
     * @return devuelve la lista
     */
    public List<Veterinario> getListaVeterinarios() {
        return listaVeterinarios;
    }

    /**
     * Funcion para devolver la lista de consultas
     * @return devuelve la lista
     */
    public List<Consulta> getListaConsultas() {
        return listaConsultas;
    }

}
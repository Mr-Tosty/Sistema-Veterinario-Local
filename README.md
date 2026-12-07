# Sistema de Gestión Veterinaria Local

## Descripción

Este repositorio contiene el código fuente de una aplicación de escritorio diseñada para la gestión integral de clínicas veterinarias como control de mascotas, dueños y consultas clínicas. El software opera de manera **100% autónoma y sin conexión a internet**, priorizando la portabilidad y la seguridad local mediante una base de datos embebida.

### Características Clave

*   **Arquitectura Modular:** Estructura limpia basada en el estándar de Maven (`src/main/java`).
*   **Persistencia Local Autónoma:** Gestión de datos estructurada mediante archivos de bases de datos locales independientes.
*   **Portabilidad Garantizada:** Diseñado con módulos listos para la importación y exportación masiva de expedientes.

### Requisitos de Compilación y Previos

*   **JDK:** Java 25 o superior.
*   **Gestor de Dependencias:** Apache Maven.
* Un IDE compatible como **IntelliJ IDEA**, **NetBeans** o **Eclipse**.

### Pasos para ejecutar el proyecto

1. **Obtener la URL y clonar el repositorio:**
   * En la página principal de este repositorio en GitHub, haz clic en el botón verde **`<> Code`**.
   * Asegúrate de estar en la pestaña **`HTTPS`** y copia el enlace del repositorio.
   * Abre tu terminal y ejecuta:
     ```bash
     git clone <URL-COPIADA-DEL-REPOSITORIO>
     ```

2. **Abrir el proyecto:**
   Abre la carpeta clonada en tu IDE de preferencia y asegúrate de que el proyecto esté configurado para compilar con **JDK 25**.

3. **Ejecutar la aplicación:**
   * Ubica la clase lanzadora **`Inicio.java`** (encargada de inicializar y desplegar la `VentanaPrincipal`).
   * Ejecuta el método `main` de dicha clase (`Click derecho -> Run 'Inicio.main()'`).
   * *Nota:* Al iniciar por primera vez, el sistema buscará o generará automáticamente el archivo local `datos_veterinaria.txt` para mantener la persistencia de los registros.
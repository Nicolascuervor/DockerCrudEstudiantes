
package gestion;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * CRUD basico de estudiantes mediante interfaz de consola.
 */
public class CrudEstudiantes {

    // Instancia centralizada para registro de eventos
    private static final Logger logger = Logger.getLogger(CrudEstudiantes.class.getName());

    /**
     * Orquesta el flujo principal y el ciclo de eventos de la aplicación.
     */
    public static void iniciar() {
        // Inicialización de recursos
        List<String> estudiantes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        logger.info("Sistema de Gestión de Estudiantes Iniciado");

        // Bucle principal de interacción
        while (true) {
            try {
                // Despliegue del menú visual usando Text Blocks para legibilidad
                logger.info("""
                        
                        Seleccione una opción:
                        1. Agregar estudiante
                        2. Eliminar estudiante por nombre
                        3. Mostrar listado de estudiantes
                        4. Buscar estudiante específico
                        5. Terminar ejecución
                        """);

                logger.info("Su opción: ");

                // Captura y conversión segura de la entrada del usuario
                String entrada = scanner.nextLine();
                int opcion = Integer.parseInt(entrada);

                // Enrutamiento de la lógica de negocio según la selección
                switch (opcion) {
                    case 1 -> agregarEstudiante(estudiantes, scanner);
                    case 2 -> eliminarEstudiante(estudiantes, scanner);
                    case 3 -> listarEstudiantes(estudiantes);
                    case 4 -> buscarEstudiante(estudiantes, scanner);
                    case 5 -> {
                        logger.info("Cerrando sistema...");
                        return; // Finalización controlada del programa
                    }
                    default -> logger.warning("Opción no válida. Intente del 1 al 5.");
                }
            } catch (NumberFormatException _) {
                // Manejo defensivo contra entradas no numéricas
                logger.severe("Error: Por favor ingrese un valor numérico válido.");
            }
        }
    }

    /**
     * Metodo para guardar un nuevo estudiante tras validar que el dato no esté vacío.
     */
    static void agregarEstudiante(List<String> estudiantes, Scanner scanner) {
        logger.info("Ingrese el nombre del estudiante a agregar: ");
        String nombre = scanner.nextLine();

        // Validación de integridad de datos
        if (!nombre.trim().isEmpty()) {
            estudiantes.add(nombre);
            // Registro con parámetros formateados (Optimización de rendimiento)
            logger.log(Level.INFO, "Estudiante \"{0}\" agregado exitosamente.", nombre);
        } else {
            logger.warning("No se puede agregar un nombre vacío.");
        }
    }

    /**
     * Elimina un registro existente basado en coincidencia exacta.
     */
    static void eliminarEstudiante(List<String> estudiantes, Scanner scanner) {
        logger.info("Ingrese el nombre del estudiante a eliminar: ");
        String nombre = scanner.nextLine();

        // Intento de eliminación y notificación de resultado
        if (estudiantes.remove(nombre)) {
            logger.info("Estudiante eliminado exitosamente.");
        } else {
            logger.warning("Estudiante no encontrado.");
        }
    }

    /**
     * Recorre y visualiza el estado actual del repositorio de estudiantes.
     */
    static void listarEstudiantes(List<String> estudiantes) {
        logger.info("\n--- Listado de Estudiantes ---");

        if (estudiantes.isEmpty()) {
            logger.info("(La lista está vacía)");
        } else {
            // Iteración y formateo de salida para cada elemento
            for (String estudiante : estudiantes) {
                logger.log(Level.INFO, "- {0}", estudiante);
            }
        }
        logger.info("------------------------------");
    }

    /**
     * Verifica la existencia de una entidad en la lista
     */
    static void buscarEstudiante(List<String> estudiantes, Scanner scanner) {
        logger.info("Ingrese el nombre del estudiante a buscar: ");
        String nombre = scanner.nextLine();
        // Evaluación lógica de existencia
        if (estudiantes.contains(nombre)) {
            logger.log(Level.INFO, "Estudiante \"{0}\" SÍ está inscrito.", nombre);
        } else {
            logger.log(Level.INFO, "El estudiante \"{0}\" NO está inscrito.", nombre);
        }
    }

    // Punto de entrada de la aplicación
    public static void main(String[] args) {
        CrudEstudiantes.iniciar();
    }
}

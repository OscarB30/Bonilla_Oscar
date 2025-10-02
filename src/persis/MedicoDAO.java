package persis;

import modelo.Medico;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Data Access Object (DAO) para la gestión de objetos Medico.
 * Utiliza serialización de Java para guardar y cargar la lista de médicos
 * en un archivo binario.
 */
public class MedicoDAO {

    private static final String ARCHIVO_MEDICOS = "medicos.dat";

    /**
     * Carga la lista de médicos desde el archivo binario.
     * Si el archivo no existe, devuelve una lista vacía.
     * @return Una lista de objetos Medico.
     */
    @SuppressWarnings("unchecked")
    public List<Medico> cargarMedicos() {
        List<Medico> medicos = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_MEDICOS))) {
            // Se realiza un casting para convertir el objeto leído de vuelta a List<Medico>
            medicos = (List<Medico>) ois.readObject();
            System.out.println("Médicos cargados exitosamente desde " + ARCHIVO_MEDICOS);

        } catch (FileNotFoundException e) {
            // Esto es normal la primera vez que se ejecuta la aplicación
            System.out.println("Archivo de médicos no encontrado. Iniciando lista vacía.");
        } catch (IOException | ClassNotFoundException e) {
            // Captura errores de lectura o si la estructura de la clase Medico cambió
            System.err.println("Error al cargar médicos: " + e.getMessage());
            e.printStackTrace();
        }
        return medicos;
    }

    /**
     * Guarda la lista actual de médicos en el archivo binario.
     * @param medicos La lista de Medico a guardar.
     */
    public void guardarMedicos(List<Medico> medicos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_MEDICOS))) {
            oos.writeObject(medicos);
            System.out.println("Médicos guardados exitosamente en " + ARCHIVO_MEDICOS);
        } catch (IOException e) {
            System.err.println("Error al guardar médicos: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
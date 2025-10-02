package persis;

import modelo.Cita;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {
    private static final String ARCHIVO_CITAS = "citas.dat";

    // Simulación de persistencia de una lista de citas
    @SuppressWarnings("unchecked")
    public List<Cita> cargarCitas() {
        List<Cita> citas = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_CITAS))) {
            citas = (List<Cita>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de citas no encontrado. Creando lista vacía.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return citas;
    }

    public void guardarCitas(List<Cita> citas) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_CITAS))) {
            oos.writeObject(citas);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
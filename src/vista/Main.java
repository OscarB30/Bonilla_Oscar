package vista;

import controlador.CitaControl;
import controlador.CitaControl;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Asegura que la UI se ejecute en el Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            Ventana vista = new Ventana();
            new CitaControl(vista); // Instancia el controlador para conectar la lógica
        });
    }
}
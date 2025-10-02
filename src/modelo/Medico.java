package modelo;

import java.io.Serializable;

public class Medico implements Serializable {
    private String cedula;
    private String contrasena;
    private String nombreCompleto;
    private String especialidad;
    private String barrio;
    private String telefono;

    public Medico(String cedula, String contrasena, String nombreCompleto, String especialidad, String barrio, String telefono) {
        this.cedula = cedula;
        this.contrasena = contrasena;
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
        this.barrio = barrio;
        this.telefono = telefono;
    }

    // Getters
    public String getCedula() { return cedula; }
    public String getContrasena() { return contrasena; }
    public String getNombreCompleto() { return nombreCompleto; }
    // ... otros getters
}
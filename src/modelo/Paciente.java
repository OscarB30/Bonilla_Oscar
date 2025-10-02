package modelo;

import java.io.Serializable;

public class Paciente implements Serializable {
    private String cedula;
    private String nombre;
    private int edad;

    public Paciente(String cedula, String nombre, int edad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters y Setters
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    // ... otros setters si son necesarios
}
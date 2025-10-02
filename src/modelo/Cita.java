package modelo;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.LocalDate;

public class Cita implements Serializable {
    private static final long serialVersionUID = 1L; // Para serialización
    private Paciente paciente;
    private LocalDate fecha;
    private LocalTime hora;
    private CitaEstado estado;
    private String descripcion;
    private String formulaMedica;
    private String examenesRecomendados;

    public Cita(Paciente paciente, LocalDate fecha, LocalTime hora) {
        this.paciente = paciente;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = CitaEstado.PROGRAMADA;
    }

    // Getters y Setters
    public Paciente getPaciente() { return paciente; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
    public CitaEstado getEstado() { return estado; }
    public void setEstado(CitaEstado estado) { this.estado = estado; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getFormulaMedica() { return formulaMedica; }
    public void setFormulaMedica(String formulaMedica) { this.formulaMedica = formulaMedica; }
    public String getExamenesRecomendados() { return examenesRecomendados; }
    public void setExamenesRecomendados(String examenesRecomendados) { this.examenesRecomendados = examenesRecomendados; }
}
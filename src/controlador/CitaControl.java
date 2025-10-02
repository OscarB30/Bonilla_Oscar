package controlador;

import modelo.*; // Asegúrate de que tus clases de modelo (Medico, Cita, etc.) estén en el paquete 'modelo'
import persis.CitaDAO; // <-- PAQUETE CORREGIDO
import persis.MedicoDAO; // <-- PAQUETE CORREGIDO
import vista.Ventana;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.awt.*; // Necesario para Color y Dimension en crearTarjetaCita

public class CitaControl extends MouseAdapter implements ActionListener {

    private Ventana vista;
    private CitaDAO citaDAO;
    private MedicoDAO medicoDAO;
    private List<Medico> medicosRegistrados;
    private List<Cita> citas;
    private Medico medicoActual;
    private Cita citaEnCurso;

    // =======================================================
    // CONSTRUCTOR
    // =======================================================
    public CitaControl(Ventana vista) {
        this.vista = vista;
        this.citaDAO = new CitaDAO();
        this.medicoDAO = new MedicoDAO();

        // Cargar/Inicializar datos simulados
        this.medicosRegistrados = medicoDAO.cargarMedicos();
        if (this.medicosRegistrados.isEmpty()) {
            this.medicosRegistrados = inicializarMedicosSimulados();
        }
        this.citas = inicializarCitasSimuladas();

        // Conectar Listeners de Botones y Navegación
        vista.addLoginListener(this);
        vista.addRegistroListener(this);
        vista.addFinalizarCitaListener(this);
        vista.addBuscarHistorialListener(this);
        vista.addNavegacionListener(this);
        vista.addVolverHistorialListener(this); // <-- CONEXIÓN DEL BOTÓN VOLVER

        // Conectar MouseListeners (Enlaces)
        vista.addIrARegistroListener(this);
        vista.addIrALoginListener(this);
    }

    // =======================================================
    // DATOS DE PRUEBA Y SIMULACIÓN
    // =======================================================
    private List<Medico> inicializarMedicosSimulados() {
        List<Medico> lista = new ArrayList<>();
        // Medico de prueba para Login: Cédula: 111, Contraseña: 123
        lista.add(new Medico("111", "123", "Oscar Bonilla Buitrago", "Cardiología", "Centro", "3100000000"));
        medicoDAO.guardarMedicos(lista);
        return lista;
    }

    private List<Cita> inicializarCitasSimuladas() {
        List<Cita> lista = citaDAO.cargarCitas();
        if (lista.isEmpty()) {
            LocalDate hoy = LocalDate.of(2025, 9, 18); // Fecha de ejemplo

            // Citas Programadas
            lista.add(new Cita(new Paciente("222", "Beatriz Solano", 32), hoy, LocalTime.of(9, 30)));
            lista.add(new Cita(new Paciente("333", "Daniel Vega", 50), hoy, LocalTime.of(10, 0)));
            lista.add(new Cita(new Paciente("444", "Elena Mora", 24), hoy, LocalTime.of(10, 30)));
            lista.add(new Cita(new Paciente("555", "Fabio Castro", 56), hoy, LocalTime.of(11, 0)));

            // Cita marcada como INASISTENCIA (para historial y dashboard)
            Cita inasistencia = new Cita(new Paciente("111", "Carlos Ruiz", 45), hoy, LocalTime.of(9, 0));
            inasistencia.setEstado(CitaEstado.INASISTENCIA);
            lista.add(inasistencia);

            citaDAO.guardarCitas(lista);
        }
        return lista;
    }

    // =======================================================
    // MANEJO DE EVENTOS (ActionListener para Botones)
    // =======================================================
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnIniciarSesion) {
            autenticarMedico();
        } else if (e.getSource() == vista.btnRegistrarse) {
            registrarMedico();
        } else if (e.getSource() == vista.btnGuardarFinalizar) {
            finalizarCita();
        } else if (e.getSource() == vista.btnBuscarFecha) {
            buscarHistorial();
        } else if (e.getSource() == vista.btnDashboard || e.getSource() == vista.btnVolverHistorial) {
            // Lógica unificada para ir al Dashboard
            vista.mostrarPanel(vista.panelDashboard);
            actualizarDashboardCitas();
        } else if (e.getSource() == vista.btnHistorial) {
            vista.mostrarPanel(vista.panelHistorial);
            buscarHistorial();
        }
        // Lógica para botones dinámicos (Atender y Faltar en tarjetas)
        else if (e.getActionCommand().startsWith("ATENDER_")) {
            String cedulaPaciente = e.getActionCommand().substring(8);
            iniciarAtencionCita(cedulaPaciente);
        } else if (e.getActionCommand().startsWith("FALTAR_")) {
            String cedulaPaciente = e.getActionCommand().substring(7);
            marcarInasistencia(cedulaPaciente);
        }
    }

    // =======================================================
    // MANEJO DE EVENTOS (MouseListener para Enlaces)
    // =======================================================
    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == vista.lblIrARegistro) {
            vista.mostrarPanel(vista.panelRegistro);
        } else if (e.getSource() == vista.lblIrALogin) {
            vista.mostrarPanel(vista.panelLogin);
        }
    }

    // =======================================================
    // LÓGICA DE REGISTRO Y AUTENTICACIÓN
    // =======================================================
    private void registrarMedico() {
        String cedula = vista.txtCedulaReg.getText().trim();
        String contrasena = vista.txtContrasenaReg.getText().trim();
        String nombre = vista.txtNombreReg.getText().trim();
        String especialidad = vista.txtEspecialidadReg.getText().trim();
        String barrio = vista.txtBarrioReg.getText().trim();
        String telefono = vista.txtTelefonoReg.getText().trim();

        if (cedula.isEmpty() || contrasena.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Cédula, Contraseña y Nombre son campos obligatorios.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (medicosRegistrados.stream().anyMatch(m -> m.getCedula().equals(cedula))) {
            JOptionPane.showMessageDialog(vista, "La cédula ya está registrada.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Medico nuevoMedico = new Medico(cedula, contrasena, nombre, especialidad, barrio, telefono);
        medicosRegistrados.add(nuevoMedico);
        medicoDAO.guardarMedicos(medicosRegistrados);

        JOptionPane.showMessageDialog(vista, "Médico registrado con éxito. Ahora puede iniciar sesión.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        vista.txtCedulaLogin.setText(cedula);
        vista.txtContrasenaLogin.setText("");
        vista.mostrarPanel(vista.panelLogin);
    }

    private void autenticarMedico() {
        String cedula = vista.txtCedulaLogin.getText();
        String contrasena = vista.txtContrasenaLogin.getText();

        for (Medico m : medicosRegistrados) {
            if (m.getCedula().equals(cedula) && m.getContrasena().equals(contrasena)) {
                medicoActual = m;
                vista.lblBienvenidaMedico.setText("Bienvenida, " + m.getNombreCompleto());
                vista.mostrarPanel(vista.panelDashboard);
                actualizarDashboardCitas();
                return;
            }
        }
        JOptionPane.showMessageDialog(vista, "Cédula o contraseña incorrectos.", "Error de Autenticación", JOptionPane.ERROR_MESSAGE);
    }

    // =======================================================
    // LÓGICA DE DASHBOARD Y TARJETAS
    // =======================================================
    private void actualizarDashboardCitas() {
        LocalDate diaSeleccionado = LocalDate.of(2025, 9, 18);
        vista.panelCitasDia.removeAll();

        JLabel lblTitulo = new JLabel("Citas para Hoy (" + diaSeleccionado.getDayOfWeek().toString() + ", " + diaSeleccionado.toString() + ")");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        vista.panelCitasDia.add(lblTitulo);

        JPanel contenedorTarjetas = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        contenedorTarjetas.setOpaque(false);

        for (Cita c : citas) {
            if (c.getFecha().isEqual(diaSeleccionado)) {
                contenedorTarjetas.add(crearTarjetaCita(c));
            }
        }

        if (contenedorTarjetas.getComponentCount() == 0) {
            contenedorTarjetas.add(new JLabel("No hay citas programadas para hoy.", JLabel.CENTER));
        }

        vista.panelCitasDia.add(contenedorTarjetas);
        vista.panelCitasDia.revalidate();
        vista.panelCitasDia.repaint();
    }

    private JPanel crearTarjetaCita(Cita cita) {
        // Uso de vista.RoundedPanel (asume que está en el paquete 'vista')
        JPanel tarjeta = new vista.RoundedPanel(new BorderLayout(8, 8), 15);
        tarjeta.setPreferredSize(new Dimension(280, 160));
        tarjeta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Color bgColor;
        Color statusColor;
        if (cita.getEstado() == CitaEstado.INASISTENCIA) {
            bgColor = new Color(255, 230, 230);
            statusColor = new Color(180, 0, 0);
        } else if (cita.getEstado() == CitaEstado.ATENDIDA) {
            bgColor = new Color(230, 255, 230);
            statusColor = new Color(50, 200, 50);
        } else {
            bgColor = new Color(230, 240, 255);
            statusColor = new Color(0, 123, 255);
        }
        tarjeta.setBackground(bgColor);

        // Contenido de la Tarjeta
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel lblEstado = new JLabel(cita.getEstado().toString());
        lblEstado.setFont(new Font("Arial", Font.BOLD, 12));
        lblEstado.setForeground(statusColor);
        topPanel.add(lblEstado, BorderLayout.WEST);

        JLabel lblHora = new JLabel("🕒 " + cita.getHora().toString());
        lblHora.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(lblHora, BorderLayout.EAST);
        tarjeta.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.setOpaque(false);
        centerPanel.add(new JLabel("👤 " + cita.getPaciente().getNombre()));
        centerPanel.add(new JLabel("ID: " + cita.getPaciente().getCedula() + " - " + cita.getPaciente().getEdad() + " años"));
        tarjeta.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        bottomPanel.setOpaque(false);

        if (cita.getEstado() == CitaEstado.PROGRAMADA) {
            JButton btnAtender = new JButton("Atender Cita");
            btnAtender.setActionCommand("ATENDER_" + cita.getPaciente().getCedula());
            btnAtender.addActionListener(this);

            JButton btnInasistencia = new JButton("Inasistencia");
            btnInasistencia.setActionCommand("FALTAR_" + cita.getPaciente().getCedula());
            btnInasistencia.addActionListener(this);

            bottomPanel.add(btnAtender);
            bottomPanel.add(btnInasistencia);
        } else {
            // Mostrar mensaje de estado finalizado
            JLabel lblFinalStatus = new JLabel(cita.getEstado() == CitaEstado.ATENDIDA ? "Cita Atendida y Finalizada" : "Paciente no asistió.", JLabel.CENTER);
            lblFinalStatus.setForeground(statusColor);
            bottomPanel.add(lblFinalStatus);
        }

        tarjeta.add(bottomPanel, BorderLayout.SOUTH);
        return tarjeta;
    }

    // =======================================================
    // LÓGICA DE ATENCIÓN Y FINALIZACIÓN
    // =======================================================
    private void iniciarAtencionCita(String cedulaPaciente) {
        citaEnCurso = citas.stream()
                .filter(c -> c.getPaciente().getCedula().equals(cedulaPaciente) && c.getEstado() == CitaEstado.PROGRAMADA)
                .findFirst()
                .orElse(null);

        if (citaEnCurso != null) {
            vista.lblPacienteAtencion.setText("Atención de Cita - Paciente: " + citaEnCurso.getPaciente().getNombre());
            vista.txtDescripcion.setText(citaEnCurso.getDescripcion() != null ? citaEnCurso.getDescripcion() : "Notas clínicas...");
            vista.txtFormulaMedica.setText(citaEnCurso.getFormulaMedica() != null ? citaEnCurso.getFormulaMedica() : "");
            vista.txtExamenes.setText(citaEnCurso.getExamenesRecomendados() != null ? citaEnCurso.getExamenesRecomendados() : "");
            vista.mostrarPanel(vista.panelAtencionCita);
        } else {
            JOptionPane.showMessageDialog(vista, "No se encontró la cita programada.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void finalizarCita() {
        if (citaEnCurso == null) return;

        citaEnCurso.setDescripcion(vista.txtDescripcion.getText());
        citaEnCurso.setFormulaMedica(vista.txtFormulaMedica.getText());
        citaEnCurso.setExamenesRecomendados(vista.txtExamenes.getText());
        citaEnCurso.setEstado(CitaEstado.ATENDIDA);
        citaDAO.guardarCitas(citas);

        JOptionPane.showMessageDialog(vista,
                "Cita finalizada. Fórmula y exámenes enviados a: " + citaEnCurso.getPaciente().getNombre(),
                "Cita Finalizada", JOptionPane.INFORMATION_MESSAGE);

        this.citaEnCurso = null;
        vista.mostrarPanel(vista.panelDashboard);
        actualizarDashboardCitas();
    }

    private void marcarInasistencia(String cedulaPaciente) {
        Cita cita = citas.stream()
                .filter(c -> c.getPaciente().getCedula().equals(cedulaPaciente) && c.getEstado() == CitaEstado.PROGRAMADA)
                .findFirst()
                .orElse(null);

        if (cita != null) {
            cita.setEstado(CitaEstado.INASISTENCIA);
            citaDAO.guardarCitas(citas);
            actualizarDashboardCitas();
            JOptionPane.showMessageDialog(vista, "Cita marcada como INASISTENCIA.", "Estado Actualizado", JOptionPane.WARNING_MESSAGE);
        }
    }

    // =======================================================
    // LÓGICA DE HISTORIAL
    // =======================================================
    private void buscarHistorial() {
        try {
            LocalDate fechaBusqueda = LocalDate.parse(vista.txtFechaHistorial.getText());
            cargarHistorial(fechaBusqueda);

        } catch (java.time.format.DateTimeParseException ex) {
            // Cargar la fecha de ejemplo por defecto si hay un error
            cargarHistorial(LocalDate.of(2025, 9, 18));
        }
    }

    private void cargarHistorial(LocalDate fecha) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) vista.tablaHistorial.getModel();
        model.setRowCount(0);

        for (Cita c : citas) {
            // Solo muestra citas que NO están PROGRAMADAS (Atendidas o Inasistencia)
            if (c.getFecha().isEqual(fecha) && c.getEstado() != CitaEstado.PROGRAMADA) {
                Object[] row = new Object[]{
                        c.getHora().toString(),
                        c.getPaciente().getNombre(),
                        c.getPaciente().getCedula(),
                        c.getEstado().toString()
                };
                model.addRow(row);
            }
        }

        if (model.getRowCount() == 0) {
            // Mensaje de que no hay citas en el historial para esa fecha
        }
    }
}
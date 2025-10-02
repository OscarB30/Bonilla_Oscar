package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.time.LocalDate;

public class Ventana extends JFrame {

    // =======================================================
    // --- Paneles y Componentes (PUBLICOS) ---
    // =======================================================
    public JPanel panelLogin;
    public JPanel panelRegistro;
    public JPanel panelDashboard;
    public JPanel panelAtencionCita;
    public JPanel panelHistorial;

    // Login/Registro
    public JTextField txtCedulaLogin, txtContrasenaLogin;
    public JButton btnIniciarSesion, btnRegistrarse;
    public JLabel lblIrARegistro, lblIrALogin;
    public JTextField txtCedulaReg, txtContrasenaReg, txtNombreReg, txtEspecialidadReg, txtBarrioReg, txtTelefonoReg;

    // Dashboard
    public JLabel lblBienvenidaMedico;
    public JPanel panelCitasDia;
    public JButton btnDashboard, btnHistorial;

    // Atencion de Cita
    public JLabel lblPacienteAtencion;
    public JTabbedPane tabbedPaneAtencion;
    public JTextArea txtDescripcion, txtFormulaMedica, txtExamenes;
    public JButton btnGuardarFinalizar;

    // Historial
    public JTable tablaHistorial;
    public JButton btnBuscarFecha;
    public JTextField txtFechaHistorial;
    public JButton btnVolverHistorial; // <-- BOTÓN AGREGADO

    // =======================================================
    // --- CONSTRUCTOR Y SETUP ---
    // =======================================================
    public Ventana() {
        setTitle("ClinicFlow - Gestión Médica");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(245, 245, 245));

        inicializarPaneles();

        mostrarPanel(panelLogin);

        setVisible(true);
    }

    private void inicializarPaneles() {
        panelLogin = crearPanelLogin();
        panelRegistro = crearPanelRegistro();
        panelDashboard = crearPanelDashboard();
        panelAtencionCita = crearPanelAtencionCita();
        panelHistorial = crearPanelHistorial(); // <-- Se llama el método
    }

    // =======================================================
    // --- DISEÑO DE PANTALLAS (Redondeado) ---
    // =======================================================

    private JPanel crearPanelLogin() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);

        JPanel card = new RoundedPanel(new GridBagLayout(), 25);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("ClinicFlow");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(lblTitulo, gbc);

        JLabel lblSub = new JLabel("Inicie sesión en su cuenta");
        lblSub.setForeground(Color.GRAY);
        gbc.gridy = 1; card.add(lblSub, gbc);

        txtCedulaLogin = new JTextField(20);
        txtContrasenaLogin = new JPasswordField(20);

        gbc.gridwidth = 2;
        gbc.gridx = 0; gbc.gridy = 2; card.add(new JLabel("Número de Cédula"), gbc);
        gbc.gridy = 3; card.add(txtCedulaLogin, gbc);
        gbc.gridy = 4; card.add(new JLabel("Contraseña"), gbc);
        gbc.gridy = 5; card.add(txtContrasenaLogin, gbc);

        btnIniciarSesion = new JButton("Iniciar Sesión");
        btnIniciarSesion.setBackground(new Color(0, 123, 255));
        btnIniciarSesion.setForeground(Color.WHITE);
        btnIniciarSesion.setOpaque(true);
        btnIniciarSesion.setBorderPainted(false);
        gbc.gridy = 6; card.add(btnIniciarSesion, gbc);

        lblIrARegistro = new JLabel("¿No tiene una cuenta? Regístrese", JLabel.CENTER);
        lblIrARegistro.setForeground(new Color(0, 123, 255));
        gbc.gridy = 7; card.add(lblIrARegistro, gbc);

        p.add(card);
        return p;
    }

    private JPanel crearPanelRegistro() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);

        JPanel card = new RoundedPanel(new GridBagLayout(), 25);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("ClinicFlow");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        JLabel lblSub = new JLabel("Cree una nueva cuenta");
        lblSub.setForeground(Color.GRAY);

        txtCedulaReg = new JTextField(15);
        txtContrasenaReg = new JPasswordField(15);
        txtNombreReg = new JTextField(15);
        txtEspecialidadReg = new JTextField(15);
        txtBarrioReg = new JTextField(15);
        txtTelefonoReg = new JTextField(15);

        btnRegistrarse = new JButton("Registrarse");
        btnRegistrarse.setBackground(new Color(0, 123, 255));
        btnRegistrarse.setForeground(Color.WHITE);
        btnRegistrarse.setOpaque(true);
        btnRegistrarse.setBorderPainted(false);

        lblIrALogin = new JLabel("¿Ya tiene una cuenta? Inicie sesión", JLabel.CENTER);
        lblIrALogin.setForeground(new Color(0, 123, 255));

        // Títulos
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; card.add(lblTitulo, gbc);
        gbc.gridy = 1; card.add(lblSub, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 2; card.add(new JLabel("Cédula:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; card.add(txtCedulaReg, gbc);

        gbc.gridx = 0; gbc.gridy = 3; card.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; card.add(txtContrasenaReg, gbc);

        gbc.gridx = 0; gbc.gridy = 4; card.add(new JLabel("Nombre Completo:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; card.add(txtNombreReg, gbc);

        gbc.gridx = 0; gbc.gridy = 5; card.add(new JLabel("Especialidad:"), gbc);
        gbc.gridx = 1; gbc.gridy = 5; card.add(txtEspecialidadReg, gbc);

        gbc.gridx = 0; gbc.gridy = 6; card.add(new JLabel("Barrio:"), gbc);
        gbc.gridx = 1; gbc.gridy = 6; card.add(txtBarrioReg, gbc);

        gbc.gridx = 0; gbc.gridy = 7; card.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1; gbc.gridy = 7; card.add(txtTelefonoReg, gbc);

        // Botón
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2;
        card.add(btnRegistrarse, gbc);

        // Enlace
        gbc.gridy = 9;
        card.add(lblIrALogin, gbc);

        p.add(card);
        return p;
    }

    private JPanel crearPanelDashboard() {
        JPanel p = new JPanel(new BorderLayout());

        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(0, 123, 255));
        navBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        left.setOpaque(false);
        left.add(createNavButton("ClinicFlow", false, true));
        btnDashboard = createNavButton("Dashboard", true, false);
        btnHistorial = createNavButton("Historial", false, false);
        left.add(btnDashboard);
        left.add(btnHistorial);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        right.setOpaque(false);
        lblBienvenidaMedico = new JLabel("Bienvenida, [Nombre del Médico]");
        lblBienvenidaMedico.setForeground(Color.WHITE);
        right.add(lblBienvenidaMedico);

        navBar.add(left, BorderLayout.WEST);
        navBar.add(right, BorderLayout.EAST);
        p.add(navBar, BorderLayout.NORTH);

        panelCitasDia = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        panelCitasDia.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelCitasDia.setBackground(new Color(245, 245, 245));

        JScrollPane scroll = new JScrollPane(panelCitasDia);
        scroll.setBorder(null);
        p.add(scroll, BorderLayout.CENTER);

        return p;
    }

    private JButton createNavButton(String text, boolean isSelected, boolean isTitle) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        if (isTitle) {
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setBackground(new Color(0, 123, 255));
        } else {
            btn.setBackground(isSelected ? new Color(0, 80, 200) : new Color(0, 123, 255));
        }
        btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        return btn;
    }

    private JPanel crearPanelAtencionCita() {
        JPanel p = new JPanel(new BorderLayout(15, 15));
        p.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        lblPacienteAtencion = new JLabel("Atención de Cita");
        lblPacienteAtencion.setFont(new Font("Arial", Font.BOLD, 20));
        p.add(lblPacienteAtencion, BorderLayout.NORTH);

        tabbedPaneAtencion = new JTabbedPane();
        tabbedPaneAtencion.setFont(new Font("Arial", Font.PLAIN, 14));

        txtDescripcion = new JTextArea("Notas clínicas...");
        tabbedPaneAtencion.addTab("Descripción", new JScrollPane(txtDescripcion));

        txtFormulaMedica = new JTextArea("");
        tabbedPaneAtencion.addTab("Fórmula Médica", new JScrollPane(txtFormulaMedica));

        txtExamenes = new JTextArea("");
        tabbedPaneAtencion.addTab("Exámenes Recomendados", new JScrollPane(txtExamenes));

        p.add(tabbedPaneAtencion, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> mostrarPanel(panelDashboard));
        panelBotones.add(btnCancelar);

        btnGuardarFinalizar = new JButton("Guardar y Finalizar Cita");
        btnGuardarFinalizar.setBackground(new Color(0, 123, 255));
        btnGuardarFinalizar.setForeground(Color.WHITE);
        btnGuardarFinalizar.setOpaque(true);
        btnGuardarFinalizar.setBorderPainted(false);
        panelBotones.add(btnGuardarFinalizar);
        p.add(panelBotones, BorderLayout.SOUTH);

        return p;
    }

    private JPanel crearPanelHistorial() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        p.setBackground(new Color(245, 245, 245));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel lblTitulo = new JLabel("Historial de Citas");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(lblTitulo, BorderLayout.WEST);

        // Búsqueda por Fecha
        JPanel panelFecha = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelFecha.setOpaque(false);
        panelFecha.add(new JLabel("Seleccionar fecha:"));
        txtFechaHistorial = new JTextField(LocalDate.now().toString(), 10);
        btnBuscarFecha = new JButton("Buscar");

        panelFecha.add(txtFechaHistorial);
        panelFecha.add(btnBuscarFecha);

        topPanel.add(panelFecha, BorderLayout.EAST);
        p.add(topPanel, BorderLayout.NORTH);

        // Tabla de Historial
        String[] columnas = {"HORA", "PACIENTE", "CÉDULA", "ESTADO"};

        JPanel tableContainer = new RoundedPanel(new BorderLayout(), 15);
        tableContainer.setBackground(Color.WHITE);

        tablaHistorial = new JTable(new javax.swing.table.DefaultTableModel(new Object[0][columnas.length], columnas));
        tablaHistorial.setRowHeight(35);
        tablaHistorial.setFont(new Font("Arial", Font.PLAIN, 14));
        tablaHistorial.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tablaHistorial.getTableHeader().setBackground(new Color(240, 240, 240));

        JScrollPane scrollPane = new JScrollPane(tablaHistorial);
        scrollPane.setBorder(null);

        tableContainer.add(scrollPane, BorderLayout.CENTER);
        p.add(tableContainer, BorderLayout.CENTER);

        // Botón Volver (CRÍTICO para el requerimiento)
        JPanel panelBotonVolver = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBotonVolver.setOpaque(false);

        btnVolverHistorial = new JButton("← Volver al Dashboard");
        btnVolverHistorial.setBackground(new Color(150, 150, 150));
        btnVolverHistorial.setForeground(Color.WHITE);
        btnVolverHistorial.setOpaque(true);
        btnVolverHistorial.setBorderPainted(false);

        panelBotonVolver.add(btnVolverHistorial);
        p.add(panelBotonVolver, BorderLayout.SOUTH);

        return p;
    }

    // =======================================================
    // --- MANEJO DE VISTAS Y LISTENERS ---
    // =======================================================
    public void mostrarPanel(JPanel panel) {
        getContentPane().removeAll();
        getContentPane().add(panel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    public void addLoginListener(ActionListener listener) {
        if (btnIniciarSesion != null) btnIniciarSesion.addActionListener(listener);
    }

    public void addRegistroListener(ActionListener listener) {
        if (btnRegistrarse != null) btnRegistrarse.addActionListener(listener);
    }

    public void addFinalizarCitaListener(ActionListener listener) {
        if (btnGuardarFinalizar != null) btnGuardarFinalizar.addActionListener(listener);
    }

    public void addBuscarHistorialListener(ActionListener listener) {
        if (btnBuscarFecha != null) btnBuscarFecha.addActionListener(listener);
    }

    public void addIrARegistroListener(MouseListener listener) {
        if (lblIrARegistro != null) lblIrARegistro.addMouseListener(listener);
    }

    public void addIrALoginListener(MouseListener listener) {
        if (lblIrALogin != null) lblIrALogin.addMouseListener(listener);
    }

    public void addNavegacionListener(ActionListener listener) {
        if (btnDashboard != null) btnDashboard.addActionListener(listener);
        if (btnHistorial != null) btnHistorial.addActionListener(listener);
    }

    public void addVolverHistorialListener(ActionListener listener) { // <-- MÉTODO CRÍTICO
        if (btnVolverHistorial != null) {
            btnVolverHistorial.addActionListener(listener);
        }
    }
}
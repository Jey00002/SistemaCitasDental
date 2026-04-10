package vista;

import controlador.ControladorCitas;
import modelo.ModeloCitas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class FrmPrincipal extends JFrame {

    private JTextField txtNombre, txtEdad, txtHora;
    private JButton btnRegistrar, btnBurbuja, btnSeleccion, btnInsercion, btnShell, btnQuick, btnLimpiar;
    private JTable tablaCitas;
    private DefaultTableModel modeloTabla;
    private JLabel lblEstado, lblContador;
    private ControladorCitas controlador;

    private static final Color BG_BASE = new Color(15, 17, 23);
    private static final Color BG_CARD = new Color(22, 27, 38);
    private static final Color BG_CARD2 = new Color(28, 34, 48);
    private static final Color BG_ROW_ALT = new Color(26, 32, 44);
    private static final Color BORDER_C = new Color(45, 55, 72);
    private static final Color ACCENT_BLUE = new Color(56, 139, 253);
    private static final Color ACCENT_TEAL = new Color(34, 197, 170);
    private static final Color ACCENT_ORG = new Color(251, 146, 60);
    private static final Color ACCENT_PUR = new Color(167, 139, 250);
    private static final Color ACCENT_RED = new Color(248, 81, 73);
    private static final Color TEXT_PRI = new Color(230, 237, 243);
    private static final Color TEXT_MUT = new Color(100, 116, 139);
    private static final Color TEXT_LBL = new Color(148, 163, 184);

    public FrmPrincipal() {
        ModeloCitas modelo = new ModeloCitas(100);
        controlador = new ControladorCitas(modelo);
        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Sistema de Citas Dentales ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 660);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG_BASE);
        setLayout(new BorderLayout());

        add(crearCabecera(), BorderLayout.NORTH);
        add(crearCuerpo(), BorderLayout.CENTER);
        add(crearBarraEstado(), BorderLayout.SOUTH);

        configurarListeners();
    }

    private JPanel crearCabecera() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_C),
                new EmptyBorder(14, 24, 14, 24)
        ));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setBackground(BG_CARD);

        JLabel icono = new JLabel("⬡");
        icono.setFont(new Font("Segoe UI", Font.PLAIN, 26));
        icono.setForeground(ACCENT_BLUE);

        JPanel titulos = new JPanel();
        titulos.setLayout(new BoxLayout(titulos, BoxLayout.Y_AXIS));
        titulos.setBackground(BG_CARD);

        JLabel titulo = new JLabel("Sistema de Gestión de Citas Dentales");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(TEXT_PRI);

        JLabel sub = new JLabel("Consultorio Dental  -  Huancayo, Perú");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sub.setForeground(TEXT_MUT);

        titulos.add(titulo);
        titulos.add(Box.createVerticalStrut(2));
        titulos.add(sub);
        left.add(icono);
        left.add(titulos);

        JLabel badge = new JLabel("  v1.0  ");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(ACCENT_BLUE);
        badge.setOpaque(true);
        badge.setBackground(new Color(56, 139, 253, 25));
        badge.setBorder(BorderFactory.createLineBorder(new Color(56, 139, 253, 70), 1));

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 6));
        right.setBackground(BG_CARD);
        right.add(badge);

        p.add(left, BorderLayout.WEST);
        p.add(right, BorderLayout.EAST);
        return p;
    }

    private JPanel crearCuerpo() {
        JPanel p = new JPanel(new BorderLayout(16, 0));
        p.setBackground(BG_BASE);
        p.setBorder(new EmptyBorder(18, 20, 12, 20));
        p.add(crearSidebar(), BorderLayout.WEST);
        p.add(crearAreaTabla(), BorderLayout.CENTER);
        return p;
    }

    private JPanel crearSidebar() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(BG_BASE);
        p.setPreferredSize(new Dimension(265, 0));
        p.add(crearCardFormulario());
        p.add(Box.createVerticalStrut(12));
        p.add(crearCardAlgoritmos());
        p.add(Box.createVerticalGlue());
        return p;
    }

    private JPanel crearCardFormulario() {
        JPanel card = makeCard(BG_CARD);

        card.add(seccionLabel("NUEVA CITA", ACCENT_TEAL));
        card.add(Box.createVerticalStrut(14));

        txtNombre = makeInput("Nombre completo del paciente");
        txtEdad = makeInput("Ej: 28");
        txtHora = makeInput("Ej: 09:30");

        card.add(grupoInput("Paciente", txtNombre));
        card.add(Box.createVerticalStrut(10));
        card.add(grupoInput("Edad", txtEdad));
        card.add(Box.createVerticalStrut(10));
        card.add(grupoInput("Hora de cita  (HH:MM)", txtHora));
        card.add(Box.createVerticalStrut(16));

        btnRegistrar = botonSolido("＋  Registrar Cita", ACCENT_TEAL);
        card.add(btnRegistrar);
        return card;
    }

    private JPanel crearCardAlgoritmos() {
        JPanel card = makeCard(BG_CARD2);

        card.add(seccionLabel("ORDENAR POR HORA", ACCENT_BLUE));
        card.add(Box.createVerticalStrut(14));

        btnBurbuja = botonOutline("Burbuja", ACCENT_BLUE, "O(n²) — Compara pares vecinos");
        btnSeleccion = botonOutline("Selección", ACCENT_ORG, "O(n²) — Busca el mínimo");
        btnInsercion = botonOutline("Inserción", ACCENT_PUR, "O(n²) — Inserta en posición");
        btnShell = botonOutline("Shell Sort", ACCENT_TEAL, "Depende del gap — Mejora inserción");
        btnQuick = botonOutline("Quick Sort", new Color(99, 102, 241), "O(n log n) promedio");

        card.add(btnBurbuja);
        card.add(Box.createVerticalStrut(7));
        card.add(btnSeleccion);
        card.add(Box.createVerticalStrut(7));
        card.add(btnInsercion);
        card.add(Box.createVerticalStrut(7));
        card.add(btnShell);
        card.add(Box.createVerticalStrut(7));
        card.add(btnQuick);
        card.add(Box.createVerticalStrut(12));

        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_C);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        card.add(sep);
        card.add(Box.createVerticalStrut(11));

        btnLimpiar = botonOutline("Limpiar todo", ACCENT_RED, "Elimina todas las citas");
        card.add(btnLimpiar);
        return card;
    }

    private JPanel crearAreaTabla() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(BG_BASE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_BASE);
        JLabel titulo = new JLabel("Lista de Citas Registradas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titulo.setForeground(TEXT_PRI);
        lblContador = new JLabel("0 citas");
        lblContador.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblContador.setForeground(TEXT_MUT);
        header.add(titulo, BorderLayout.WEST);
        header.add(lblContador, BorderLayout.EAST);

        String[] cols = {"  #", "  ID", "Nombre del Paciente", "Edad", "Hora"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tablaCitas = new JTable(modeloTabla) {
            public Component prepareRenderer(javax.swing.table.TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? BG_CARD : BG_ROW_ALT);
                    c.setForeground(TEXT_PRI);
                }
                return c;
            }
        };
        tablaCitas.setBackground(BG_CARD);
        tablaCitas.setForeground(TEXT_PRI);
        tablaCitas.setRowHeight(32);
        tablaCitas.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaCitas.setShowGrid(false);
        tablaCitas.setIntercellSpacing(new Dimension(0, 0));
        tablaCitas.setSelectionBackground(new Color(56, 139, 253, 55));
        tablaCitas.setSelectionForeground(TEXT_PRI);
        tablaCitas.setFillsViewportHeight(true);

        JTableHeader th = tablaCitas.getTableHeader();
        th.setBackground(new Color(18, 22, 34));
        th.setForeground(TEXT_MUT);
        th.setFont(new Font("Segoe UI", Font.BOLD, 11));
        th.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_C));
        th.setReorderingAllowed(false);
        ((DefaultTableCellRenderer) th.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.LEFT);

        // Anchos
        tablaCitas.getColumnModel().getColumn(0).setPreferredWidth(40);
        tablaCitas.getColumnModel().getColumn(1).setPreferredWidth(55);
        tablaCitas.getColumnModel().getColumn(2).setPreferredWidth(210);
        tablaCitas.getColumnModel().getColumn(3).setPreferredWidth(60);
        tablaCitas.getColumnModel().getColumn(4).setPreferredWidth(80);

        // Centrar columnas numéricas
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i : new int[]{0, 1, 3, 4}) {
            tablaCitas.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        JScrollPane scroll = new JScrollPane(tablaCitas);
        scroll.setBackground(BG_CARD);
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_C, 1));

        p.add(header, BorderLayout.NORTH);
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    private JPanel crearBarraEstado() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(10, 12, 18));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_C),
                new EmptyBorder(7, 20, 7, 20)
        ));

        lblEstado = new JLabel(" Listo. Ingresa los datos del paciente y presiona Registrar Cita.");
        lblEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblEstado.setForeground(TEXT_MUT);

        JLabel autor = new JLabel("Jacob Lopez · UTP Huancayo");
        autor.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        autor.setForeground(new Color(55, 65, 80));

        p.add(lblEstado, BorderLayout.WEST);
        p.add(autor, BorderLayout.EAST);
        return p;
    }

    private void configurarListeners() {

        btnRegistrar.addActionListener((ActionEvent e) -> {
            String nombre = getVal(txtNombre);
            String edadTx = getVal(txtEdad);
            String hora = getVal(txtHora);

            if (nombre.isEmpty() || edadTx.isEmpty() || hora.isEmpty()) {
                error("Completa todos los campos antes de registrar.");
                return;
            }
            int edad;
            try {
                edad = Integer.parseInt(edadTx);
                if (edad <= 0 || edad > 120) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                error("La edad debe ser un número válido entre 1 y 120.");
                return;
            }
            if (!hora.matches("^([01]?\\d|2[0-3]):[0-5]\\d$")) {
                error("Formato de hora inválido. Usa HH:MM  (ej. 09:30).");
                return;
            }

            // Guardamos la cita dentro de la matriz bidimensional del gestor.
            // Cada registro ocupa una fila completa con 4 columnas.
            boolean ok = controlador.registrarCita(nombre, String.valueOf(edad), hora);
            if (!ok) {
                error("No se pueden registrar más citas. Capacidad máxima: " + controlador.getCapacidad());
                return;
            }

            actualizarTabla();
            limpiarCampos();
            estado("✔  Cita registrada — " + nombre + " a las " + hora, ACCENT_TEAL);
        });

        btnBurbuja.addActionListener(e -> {
            if (!hayCitas()) {
                return;
            }
            controlador.ordenarBurbuja();
            actualizarTabla();
            estado("Ordenamiento Burbuja aplicado.", ACCENT_BLUE);
        });

        btnSeleccion.addActionListener(e -> {
            if (!hayCitas()) {
                return;
            }
            controlador.ordenarSeleccion();
            actualizarTabla();
            estado(" Ordenamiento Selección aplicado.", ACCENT_ORG);
        });

        btnInsercion.addActionListener(e -> {
            if (!hayCitas()) {
                return;
            }
            controlador.ordenarInsercion();
            actualizarTabla();
            estado("  Ordenamiento Inserción aplicado.", ACCENT_PUR);
        });

        btnShell.addActionListener(e -> {
            if (!hayCitas()) {
                return;
            }
            controlador.ordenarShell();
            actualizarTabla();
            estado("Ordenamiento Shell aplicado.", ACCENT_TEAL);
        });

        btnQuick.addActionListener(e -> {
            if (!hayCitas()) {
                return;
            }
            controlador.ordenarQuickSort();
            actualizarTabla();
            estado("Ordenamiento Quick Sort aplicado.", new Color(99, 102, 241));
        });

        btnLimpiar.addActionListener(e -> {
            if (controlador.getCantidadCitas() == 0) {
                return;
            }
            int ok = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar todas las citas registradas?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                controlador.limpiarCitas();
                actualizarTabla();
                estado("○  Lista de citas limpiada.", ACCENT_RED);
            }
        });
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        int n = 1;
        String[][] citas = controlador.obtenerCitasActivas();

        // Recorremos cada fila de la matriz para mostrarla en la JTable.
        // fila[i][0]=ID, fila[i][1]=Nombre, fila[i][2]=Edad, fila[i][3]=Hora
        for (String[] fila : citas) {
            modeloTabla.addRow(new Object[]{
                n++,
                fila[0],
                "  " + fila[1],
                fila[2],
                fila[3]
            });
        }
        int t = controlador.getCantidadCitas();
        lblContador.setText(t + (t == 1 ? " cita" : " citas"));
    }

    private String getVal(JTextField f) {
        String t = f.getText().trim();
        if (f.getForeground().equals(TEXT_MUT)) {
            return "";
        }
        return t;
    }

    private void limpiarCampos() {
        resetInput(txtNombre, "Nombre completo del paciente");
        resetInput(txtEdad, "Ej: 28");
        resetInput(txtHora, "Ej: 09:30");
        txtNombre.requestFocus();
    }

    private void resetInput(JTextField f, String ph) {
        f.setText(ph);
        f.setForeground(TEXT_MUT);
    }

    private boolean hayCitas() {
        if (controlador.getCantidadCitas() == 0) {
            error("No hay citas registradas.");
            return false;
        }
        return true;
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private void estado(String txt, Color color) {
        lblEstado.setText(txt);
        lblEstado.setForeground(color);
    }

    private JPanel makeCard(Color bg) {
        JPanel c = new JPanel();
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
        c.setBackground(bg);
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_C, 1),
                new EmptyBorder(15, 15, 15, 15)
        ));
        return c;
    }

    private JPanel seccionLabel(String txt, Color acento) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.setOpaque(false);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel bar = new JLabel("│ ");
        bar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bar.setForeground(acento);
        JLabel lbl = new JLabel(txt);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(TEXT_MUT);
        p.add(bar);
        p.add(lbl);
        return p;
    }

    private JPanel grupoInput(String label, JTextField campo) {
        JPanel g = new JPanel();
        g.setLayout(new BoxLayout(g, BoxLayout.Y_AXIS));
        g.setOpaque(false);
        g.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(TEXT_LBL);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        g.add(lbl);
        g.add(Box.createVerticalStrut(4));
        g.add(campo);
        return g;
    }

    private JTextField makeInput(String placeholder) {
        JTextField f = new JTextField();
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setBackground(new Color(30, 37, 54));
        f.setForeground(TEXT_MUT);
        f.setCaretColor(ACCENT_BLUE);
        f.setText(placeholder);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_C, 1),
                new EmptyBorder(6, 10, 6, 10)
        ));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        f.setAlignmentX(Component.LEFT_ALIGNMENT);
        f.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (f.getForeground().equals(TEXT_MUT)) {
                    f.setText("");
                    f.setForeground(TEXT_PRI);
                }
            }

            public void focusLost(FocusEvent e) {
                if (f.getText().trim().isEmpty()) {
                    f.setText(placeholder);
                    f.setForeground(TEXT_MUT);
                }
            }
        });
        return f;
    }

    private JButton botonSolido(String txt, Color bg) {
        JButton b = new JButton(txt);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBackground(bg);
        b.setForeground(new Color(10, 15, 20));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(bg.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(bg);
            }
        });
        return b;
    }

    private JButton botonOutline(String txt, Color acento, String tooltip) {
        JButton b = new JButton(txt) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) {
                    g2.setColor(new Color(acento.getRed(), acento.getGreen(), acento.getBlue(), 22));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        b.setForeground(acento);
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(acento.getRed(), acento.getGreen(), acento.getBlue(), 90), 1),
                new EmptyBorder(6, 14, 6, 14)
        ));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setToolTipText(tooltip);
        return b;
    }
}

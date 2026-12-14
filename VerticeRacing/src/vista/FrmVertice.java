package vista;

import java.awt.Component;
import java.awt.EventQueue;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

/** Ventana principal diseñada con el editor de formularios de NetBeans. */
@SuppressWarnings("serial")
public final class FrmVertice extends javax.swing.JFrame {
    private final ControlReglajes reglajes;
    private final ControlBitacora bitacora;

    public FrmVertice() {
        initComponents();
        asociarEtiquetas();
        reglajes = new ControlReglajes(this);
        bitacora = new ControlBitacora(this);
        conectarMenus();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmVertice().setVisible(true));
    }

    private void asociarEtiquetas() {
        lblCircuito.setLabelFor(cmbCircuito);
        lblZona.setLabelFor(cmbArea);
        lblSintoma.setLabelFor(cmbSintoma);
        lblIntensidad.setLabelFor(cmbIntensidad);
        lblNotas.setLabelFor(txtNotas);
        lblNombre.setLabelFor(txtNombre);
        lblCircuitoPrueba.setLabelFor(cmbCircuitoPrueba);
        lblReferencia.setLabelFor(txtReferencia);
        lblTiempo.setLabelFor(txtTiempo);
        lblVelocidad.setLabelFor(txtVelocidad);
        lblTemperatura.setLabelFor(txtTemperatura);
        lblDistancia.setLabelFor(txtDistancia);
    }

    private void conectarMenus() {
        int atajo = getToolkit().getMenuShortcutKeyMaskEx();
        int alternativo = atajo | InputEvent.SHIFT_DOWN_MASK;
        conectar(mniGuardarBitacora, KeyEvent.VK_S, atajo, () -> enPestana(pnlBitacora, bitacora::guardarBitacora));
        conectar(mniCargarBitacora, KeyEvent.VK_O, atajo, () -> enPestana(pnlBitacora, bitacora::cargarBitacora));
        conectar(mniExportarBitacora, KeyEvent.VK_E, atajo, () -> enPestana(pnlBitacora, bitacora::exportarBitacora));
        conectar(mniGuardarSesion, KeyEvent.VK_S, alternativo, () -> enPestana(pnlReglajes, reglajes::guardarSesion));
        conectar(mniCargarSesion, KeyEvent.VK_O, alternativo, () -> enPestana(pnlReglajes, reglajes::cargarSesion));
        conectar(mniEscribirReglaje, KeyEvent.VK_E, alternativo, () -> enPestana(pnlReglajes, reglajes::escribirReglaje));
        conectar(mniLeerReglaje, KeyEvent.VK_I, atajo, () -> enPestana(pnlReglajes, reglajes::leerReglaje));
        conectar(mniSalir, KeyEvent.VK_Q, atajo,
                () -> dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));
        conectar(mniLimpiar, KeyEvent.VK_L, atajo, () -> enPestana(pnlBitacora, bitacora::limpiarFormulario));
        conectar(mniEliminar, KeyEvent.VK_DELETE, atajo, () -> enPestana(pnlBitacora, bitacora::eliminarSeleccionado));
        conectar(mniAcercaDe, KeyEvent.VK_F1, 0, () -> JOptionPane.showMessageDialog(this,
                "Vértice Racing Engineering\nProyecto de Programación II · F1 22",
                "Acerca de", JOptionPane.INFORMATION_MESSAGE));
    }

    private static void conectar(JMenuItem opcion, int tecla, int modificador, Runnable accion) {
        opcion.setAccelerator(KeyStroke.getKeyStroke(tecla, modificador));
        opcion.addActionListener(evento -> accion.run());
    }

    private void enPestana(Component pestana, Runnable accion) {
        pestanas.setSelectedComponent(pestana);
        accion.run();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoTipo = new javax.swing.ButtonGroup();
        pnlCabecera = new javax.swing.JPanel();
        lblEquipo = new javax.swing.JLabel();
        lblAplicacion = new javax.swing.JLabel();
        pestanas = new javax.swing.JTabbedPane();
        pnlReglajes = new javax.swing.JPanel();
        pnlPista = new javax.swing.JPanel();
        lblCircuito = new javax.swing.JLabel();
        cmbCircuito = new javax.swing.JComboBox<>();
        lblPista = new javax.swing.JLabel();
        pnlTrabajo = new javax.swing.JPanel();
        pnlMonoplaza = new javax.swing.JPanel();
        lblMonoplaza = new javax.swing.JLabel();
        pnlMapa = new javax.swing.JPanel();
        pnlZona = new javax.swing.JPanel();
        lblZona = new javax.swing.JLabel();
        cmbArea = new javax.swing.JComboBox<>();
        pnlValores = new javax.swing.JPanel();
        lblReglaje = new javax.swing.JLabel();
        scrollReglajes = new javax.swing.JScrollPane();
        tblReglajes = new javax.swing.JTable();
        pnlAccionesReglaje = new javax.swing.JPanel();
        btnAplicar = new javax.swing.JButton();
        btnRestablecer = new javax.swing.JButton();
        pnlFeedback = new javax.swing.JPanel();
        lblFeedback = new javax.swing.JLabel();
        pnlCamposFeedback = new javax.swing.JPanel();
        lblSintoma = new javax.swing.JLabel();
        cmbSintoma = new javax.swing.JComboBox<>();
        lblIntensidad = new javax.swing.JLabel();
        cmbIntensidad = new javax.swing.JComboBox<>();
        lblNotas = new javax.swing.JLabel();
        txtNotas = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        lblEstadoReglajes = new javax.swing.JLabel();
        pnlBitacora = new javax.swing.JPanel();
        pnlRegistro = new javax.swing.JPanel();
        pnlControlesRegistro = new javax.swing.JPanel();
        pnlDatosPrueba = new javax.swing.JPanel();
        lblRegistro = new javax.swing.JLabel();
        filaNombre = new javax.swing.JPanel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        filaCircuitoPrueba = new javax.swing.JPanel();
        lblCircuitoPrueba = new javax.swing.JLabel();
        cmbCircuitoPrueba = new javax.swing.JComboBox<>();
        pnlTipos = new javax.swing.JPanel();
        radAero = new javax.swing.JRadioButton();
        radLlantas = new javax.swing.JRadioButton();
        radFrenos = new javax.swing.JRadioButton();
        filaReferencia = new javax.swing.JPanel();
        lblReferencia = new javax.swing.JLabel();
        txtReferencia = new javax.swing.JTextField();
        filaTiempo = new javax.swing.JPanel();
        lblTiempo = new javax.swing.JLabel();
        txtTiempo = new javax.swing.JTextField();
        chkComparables = new javax.swing.JCheckBox();
        filaVelocidad = new javax.swing.JPanel();
        lblVelocidad = new javax.swing.JLabel();
        txtVelocidad = new javax.swing.JTextField();
        filaTemperatura = new javax.swing.JPanel();
        lblTemperatura = new javax.swing.JLabel();
        txtTemperatura = new javax.swing.JTextField();
        filaDistancia = new javax.swing.JPanel();
        lblDistancia = new javax.swing.JLabel();
        txtDistancia = new javax.swing.JTextField();
        pnlCrud = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        pnlHistorial = new javax.swing.JPanel();
        pnlEstadisticas = new javax.swing.JPanel();
        pnlTitulosHistorial = new javax.swing.JPanel();
        lblHistorial = new javax.swing.JLabel();
        lblTotales = new javax.swing.JLabel();
        barraComparables = new javax.swing.JProgressBar();
        scrollPruebas = new javax.swing.JScrollPane();
        tblPruebas = new javax.swing.JTable();
        pnlDetalle = new javax.swing.JPanel();
        lblResumen = new javax.swing.JLabel();
        lblEstadoBitacora = new javax.swing.JLabel();
        barraMenu = new javax.swing.JMenuBar();
        menuArchivo = new javax.swing.JMenu();
        mniGuardarBitacora = new javax.swing.JMenuItem();
        mniCargarBitacora = new javax.swing.JMenuItem();
        mniExportarBitacora = new javax.swing.JMenuItem();
        separadorSesiones = new javax.swing.JPopupMenu.Separator();
        mniGuardarSesion = new javax.swing.JMenuItem();
        mniCargarSesion = new javax.swing.JMenuItem();
        mniEscribirReglaje = new javax.swing.JMenuItem();
        mniLeerReglaje = new javax.swing.JMenuItem();
        separadorSalida = new javax.swing.JPopupMenu.Separator();
        mniSalir = new javax.swing.JMenuItem();
        menuGestion = new javax.swing.JMenu();
        mniLimpiar = new javax.swing.JMenuItem();
        mniEliminar = new javax.swing.JMenuItem();
        menuAyuda = new javax.swing.JMenu();
        mniAcercaDe = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Vértice Racing Engineering | F1 22");
        setPreferredSize(new java.awt.Dimension(1140, 745));

        pnlCabecera.setBackground(new java.awt.Color(61, 61, 61));
        pnlCabecera.setForeground(new java.awt.Color(255, 255, 255));
        pnlCabecera.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 16, 10));

        lblEquipo.setFont(new java.awt.Font("SansSerif", 1, 23)); // NOI18N
        lblEquipo.setForeground(new java.awt.Color(0, 0, 139));
        lblEquipo.setText("F-1");
        pnlCabecera.add(lblEquipo);

        lblAplicacion.setBackground(new java.awt.Color(61, 61, 61));
        lblAplicacion.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        lblAplicacion.setForeground(new java.awt.Color(64, 224, 208));
        lblAplicacion.setText("FR Programacion II");
        pnlCabecera.add(lblAplicacion);

        getContentPane().add(pnlCabecera, java.awt.BorderLayout.NORTH);

        pestanas.setBackground(new java.awt.Color(16, 35, 53));
        pestanas.setForeground(new java.awt.Color(255, 255, 255));

        pnlReglajes.setLayout(new java.awt.BorderLayout(8, 8));

        pnlPista.setBackground(new java.awt.Color(61, 61, 61));
        pnlPista.setForeground(new java.awt.Color(255, 255, 255));
        pnlPista.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 9, 4));

        lblCircuito.setBackground(new java.awt.Color(61, 61, 61));
        lblCircuito.setForeground(new java.awt.Color(255, 255, 255));
        lblCircuito.setText("Circuito");
        pnlPista.add(lblCircuito);

        cmbCircuito.setBackground(new java.awt.Color(16, 35, 53));
        cmbCircuito.setForeground(new java.awt.Color(255, 255, 255));
        cmbCircuito.setPreferredSize(new java.awt.Dimension(202, 28));
        pnlPista.add(cmbCircuito);

        lblPista.setBackground(new java.awt.Color(61, 61, 61));
        lblPista.setForeground(new java.awt.Color(255, 255, 255));
        lblPista.setText("Selecciona un circuito.");
        pnlPista.add(lblPista);

        pnlReglajes.add(pnlPista, java.awt.BorderLayout.NORTH);

        pnlTrabajo.setBackground(new java.awt.Color(0, 0, 128));
        pnlTrabajo.setLayout(new java.awt.BorderLayout(10, 0));

        pnlMonoplaza.setBackground(new java.awt.Color(0, 0, 139));
        pnlMonoplaza.setLayout(new java.awt.BorderLayout(0, 5));

        lblMonoplaza.setBackground(new java.awt.Color(0, 0, 139));
        lblMonoplaza.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblMonoplaza.setForeground(new java.awt.Color(255, 255, 255));
        lblMonoplaza.setText("Monoplaza");
        pnlMonoplaza.add(lblMonoplaza, java.awt.BorderLayout.NORTH);

        pnlMapa.setPreferredSize(new java.awt.Dimension(385, 305));
        pnlMapa.setLayout(new java.awt.BorderLayout());
        pnlMonoplaza.add(pnlMapa, java.awt.BorderLayout.CENTER);

        pnlZona.setBackground(new java.awt.Color(0, 0, 139));
        pnlZona.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 4));

        lblZona.setForeground(new java.awt.Color(255, 255, 255));
        lblZona.setText("Zona");
        pnlZona.add(lblZona);

        cmbArea.setBackground(new java.awt.Color(16, 35, 53));
        cmbArea.setForeground(new java.awt.Color(255, 255, 255));
        cmbArea.setPreferredSize(new java.awt.Dimension(150, 28));
        pnlZona.add(cmbArea);

        pnlMonoplaza.add(pnlZona, java.awt.BorderLayout.SOUTH);

        pnlTrabajo.add(pnlMonoplaza, java.awt.BorderLayout.WEST);

        pnlValores.setBackground(new java.awt.Color(0, 0, 139));
        pnlValores.setLayout(new java.awt.BorderLayout(0, 6));

        lblReglaje.setBackground(new java.awt.Color(0, 0, 139));
        lblReglaje.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblReglaje.setForeground(new java.awt.Color(255, 255, 255));
        lblReglaje.setText("Reglaje");
        pnlValores.add(lblReglaje, java.awt.BorderLayout.NORTH);

        tblReglajes.setBackground(new java.awt.Color(16, 35, 53));
        tblReglajes.setForeground(new java.awt.Color(255, 255, 255));
        tblReglajes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Parámetro", "Actual", "Propuesta"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblReglajes.setFillsViewportHeight(true);
        tblReglajes.setRowHeight(24);
        scrollReglajes.setViewportView(tblReglajes);

        pnlValores.add(scrollReglajes, java.awt.BorderLayout.CENTER);

        pnlAccionesReglaje.setBackground(new java.awt.Color(0, 0, 139));
        pnlAccionesReglaje.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 4));

        btnAplicar.setBackground(new java.awt.Color(64, 224, 208));
        btnAplicar.setForeground(new java.awt.Color(255, 255, 255));
        btnAplicar.setText("Aplicar propuesta");
        btnAplicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAplicarActionPerformed(evt);
            }
        });
        pnlAccionesReglaje.add(btnAplicar);

        btnRestablecer.setBackground(new java.awt.Color(16, 35, 53));
        btnRestablecer.setForeground(new java.awt.Color(255, 255, 255));
        btnRestablecer.setText("Restablecer base");
        btnRestablecer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestablecerActionPerformed(evt);
            }
        });
        pnlAccionesReglaje.add(btnRestablecer);

        pnlValores.add(pnlAccionesReglaje, java.awt.BorderLayout.SOUTH);

        pnlTrabajo.add(pnlValores, java.awt.BorderLayout.CENTER);

        pnlReglajes.add(pnlTrabajo, java.awt.BorderLayout.CENTER);

        pnlFeedback.setBackground(new java.awt.Color(61, 61, 61));
        pnlFeedback.setForeground(new java.awt.Color(64, 224, 208));
        pnlFeedback.setLayout(new java.awt.BorderLayout(0, 5));

        lblFeedback.setBackground(new java.awt.Color(61, 61, 61));
        lblFeedback.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblFeedback.setForeground(new java.awt.Color(61, 224, 208));
        lblFeedback.setText("Retroalimentación");
        pnlFeedback.add(lblFeedback, java.awt.BorderLayout.NORTH);

        pnlCamposFeedback.setBackground(new java.awt.Color(61, 61, 61));
        pnlCamposFeedback.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 4));

        lblSintoma.setForeground(new java.awt.Color(255, 255, 255));
        lblSintoma.setText("Síntoma");
        pnlCamposFeedback.add(lblSintoma);

        cmbSintoma.setBackground(new java.awt.Color(16, 35, 53));
        cmbSintoma.setForeground(new java.awt.Color(255, 255, 255));
        cmbSintoma.setPreferredSize(new java.awt.Dimension(245, 28));
        pnlCamposFeedback.add(cmbSintoma);

        lblIntensidad.setBackground(new java.awt.Color(61, 61, 61));
        lblIntensidad.setForeground(new java.awt.Color(255, 255, 255));
        lblIntensidad.setText("Intensidad");
        pnlCamposFeedback.add(lblIntensidad);

        cmbIntensidad.setBackground(new java.awt.Color(16, 35, 53));
        cmbIntensidad.setForeground(new java.awt.Color(255, 255, 255));
        cmbIntensidad.setPreferredSize(new java.awt.Dimension(61, 28));
        pnlCamposFeedback.add(cmbIntensidad);

        lblNotas.setBackground(new java.awt.Color(61, 61, 61));
        lblNotas.setForeground(new java.awt.Color(255, 255, 255));
        lblNotas.setText("Notas");
        pnlCamposFeedback.add(lblNotas);

        txtNotas.setBackground(new java.awt.Color(16, 35, 53));
        txtNotas.setColumns(13);
        txtNotas.setForeground(new java.awt.Color(255, 255, 255));
        pnlCamposFeedback.add(txtNotas);

        btnGenerar.setBackground(new java.awt.Color(16, 35, 53));
        btnGenerar.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerar.setText("Generar propuesta");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });
        pnlCamposFeedback.add(btnGenerar);

        pnlFeedback.add(pnlCamposFeedback, java.awt.BorderLayout.CENTER);

        lblEstadoReglajes.setBackground(new java.awt.Color(61, 61, 61));
        lblEstadoReglajes.setForeground(new java.awt.Color(64, 224, 208));
        lblEstadoReglajes.setText("Reglaje listo.");
        pnlFeedback.add(lblEstadoReglajes, java.awt.BorderLayout.SOUTH);

        pnlReglajes.add(pnlFeedback, java.awt.BorderLayout.SOUTH);

        pestanas.addTab("Puesta a punto", pnlReglajes);

        pnlBitacora.setBackground(new java.awt.Color(0, 0, 128));
        pnlBitacora.setLayout(new java.awt.BorderLayout(10, 8));

        pnlRegistro.setBackground(new java.awt.Color(61, 61, 61));
        pnlRegistro.setPreferredSize(new java.awt.Dimension(345, 440));
        pnlRegistro.setLayout(new java.awt.BorderLayout());

        pnlControlesRegistro.setBackground(new java.awt.Color(61, 61, 61));
        pnlControlesRegistro.setForeground(new java.awt.Color(255, 255, 255));
        pnlControlesRegistro.setLayout(new java.awt.BorderLayout(0, 8));

        pnlDatosPrueba.setBackground(new java.awt.Color(61, 61, 61));
        pnlDatosPrueba.setLayout(new java.awt.GridLayout(0, 1, 0, 5));

        lblRegistro.setBackground(new java.awt.Color(0, 0, 128));
        lblRegistro.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblRegistro.setForeground(new java.awt.Color(255, 255, 255));
        lblRegistro.setText("Registro de prueba");
        pnlDatosPrueba.add(lblRegistro);

        filaNombre.setBackground(new java.awt.Color(61, 61, 61));
        filaNombre.setForeground(new java.awt.Color(255, 255, 255));
        filaNombre.setLayout(new java.awt.GridLayout(1, 2, 6, 0));

        lblNombre.setBackground(new java.awt.Color(61, 61, 61));
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre de la prueba");
        filaNombre.add(lblNombre);

        txtNombre.setColumns(9);
        filaNombre.add(txtNombre);

        pnlDatosPrueba.add(filaNombre);

        filaCircuitoPrueba.setBackground(new java.awt.Color(61, 61, 61));
        filaCircuitoPrueba.setForeground(new java.awt.Color(255, 255, 255));
        filaCircuitoPrueba.setLayout(new java.awt.GridLayout(1, 2, 6, 0));

        lblCircuitoPrueba.setBackground(new java.awt.Color(61, 61, 61));
        lblCircuitoPrueba.setForeground(new java.awt.Color(255, 255, 255));
        lblCircuitoPrueba.setText("Circuito");
        filaCircuitoPrueba.add(lblCircuitoPrueba);

        cmbCircuitoPrueba.setPreferredSize(new java.awt.Dimension(140, 28));
        filaCircuitoPrueba.add(cmbCircuitoPrueba);

        pnlDatosPrueba.add(filaCircuitoPrueba);

        pnlTipos.setBackground(new java.awt.Color(61, 61, 61));
        pnlTipos.setForeground(new java.awt.Color(255, 255, 255));
        pnlTipos.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 1));

        radAero.setBackground(new java.awt.Color(61, 61, 61));
        grupoTipo.add(radAero);
        radAero.setForeground(new java.awt.Color(255, 255, 255));
        radAero.setSelected(true);
        radAero.setText("Aerodinámica");
        pnlTipos.add(radAero);

        radLlantas.setBackground(new java.awt.Color(61, 61, 61));
        grupoTipo.add(radLlantas);
        radLlantas.setForeground(new java.awt.Color(255, 255, 255));
        radLlantas.setText("Llantas");
        pnlTipos.add(radLlantas);

        radFrenos.setBackground(new java.awt.Color(61, 61, 61));
        grupoTipo.add(radFrenos);
        radFrenos.setForeground(new java.awt.Color(255, 255, 255));
        radFrenos.setText("Frenos");
        pnlTipos.add(radFrenos);

        pnlDatosPrueba.add(pnlTipos);

        filaReferencia.setBackground(new java.awt.Color(61, 61, 61));
        filaReferencia.setForeground(new java.awt.Color(255, 255, 255));
        filaReferencia.setLayout(new java.awt.GridLayout(1, 2, 6, 0));

        lblReferencia.setBackground(new java.awt.Color(61, 61, 61));
        lblReferencia.setForeground(new java.awt.Color(255, 255, 255));
        lblReferencia.setText("Referencia (s)");
        filaReferencia.add(lblReferencia);

        txtReferencia.setColumns(9);
        filaReferencia.add(txtReferencia);

        pnlDatosPrueba.add(filaReferencia);

        filaTiempo.setBackground(new java.awt.Color(61, 61, 61));
        filaTiempo.setForeground(new java.awt.Color(255, 255, 255));
        filaTiempo.setLayout(new java.awt.GridLayout(1, 2, 6, 0));

        lblTiempo.setBackground(new java.awt.Color(61, 61, 61));
        lblTiempo.setForeground(new java.awt.Color(255, 255, 255));
        lblTiempo.setText("Prueba (s)");
        filaTiempo.add(lblTiempo);

        txtTiempo.setColumns(9);
        filaTiempo.add(txtTiempo);

        pnlDatosPrueba.add(filaTiempo);

        chkComparables.setBackground(new java.awt.Color(61, 61, 61));
        chkComparables.setForeground(new java.awt.Color(255, 255, 255));
        chkComparables.setSelected(true);
        chkComparables.setText("Vueltas comparables");
        pnlDatosPrueba.add(chkComparables);

        filaVelocidad.setBackground(new java.awt.Color(61, 61, 61));
        filaVelocidad.setForeground(new java.awt.Color(255, 255, 255));
        filaVelocidad.setLayout(new java.awt.GridLayout(1, 2, 6, 0));

        lblVelocidad.setBackground(new java.awt.Color(61, 61, 61));
        lblVelocidad.setForeground(new java.awt.Color(255, 255, 255));
        lblVelocidad.setText("Velocidad punta (km/h)");
        filaVelocidad.add(lblVelocidad);

        txtVelocidad.setColumns(9);
        filaVelocidad.add(txtVelocidad);

        pnlDatosPrueba.add(filaVelocidad);

        filaTemperatura.setBackground(new java.awt.Color(61, 61, 61));
        filaTemperatura.setForeground(new java.awt.Color(255, 255, 255));
        filaTemperatura.setLayout(new java.awt.GridLayout(1, 2, 6, 0));

        lblTemperatura.setBackground(new java.awt.Color(61, 61, 61));
        lblTemperatura.setForeground(new java.awt.Color(255, 255, 255));
        lblTemperatura.setText("Temperatura de llantas (°C)");
        filaTemperatura.add(lblTemperatura);

        txtTemperatura.setColumns(9);
        filaTemperatura.add(txtTemperatura);

        pnlDatosPrueba.add(filaTemperatura);

        filaDistancia.setBackground(new java.awt.Color(61, 61, 61));
        filaDistancia.setForeground(new java.awt.Color(255, 255, 255));
        filaDistancia.setLayout(new java.awt.GridLayout(1, 2, 6, 0));

        lblDistancia.setBackground(new java.awt.Color(61, 61, 61));
        lblDistancia.setForeground(new java.awt.Color(255, 255, 255));
        lblDistancia.setText("Distancia de frenado (m)");
        filaDistancia.add(lblDistancia);

        txtDistancia.setColumns(9);
        filaDistancia.add(txtDistancia);

        pnlDatosPrueba.add(filaDistancia);

        pnlControlesRegistro.add(pnlDatosPrueba, java.awt.BorderLayout.NORTH);

        pnlCrud.setBackground(new java.awt.Color(61, 61, 61));
        pnlCrud.setForeground(new java.awt.Color(255, 255, 255));
        pnlCrud.setLayout(new java.awt.GridLayout(2, 2, 6, 6));

        btnRegistrar.setBackground(new java.awt.Color(64, 224, 208));
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnlCrud.add(btnRegistrar);

        btnModificar.setBackground(new java.awt.Color(16, 35, 53));
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        pnlCrud.add(btnModificar);

        btnEliminar.setBackground(new java.awt.Color(16, 35, 53));
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlCrud.add(btnEliminar);

        btnLimpiar.setBackground(new java.awt.Color(16, 35, 53));
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlCrud.add(btnLimpiar);

        pnlControlesRegistro.add(pnlCrud, java.awt.BorderLayout.CENTER);

        pnlRegistro.add(pnlControlesRegistro, java.awt.BorderLayout.NORTH);

        pnlBitacora.add(pnlRegistro, java.awt.BorderLayout.WEST);

        pnlHistorial.setBackground(new java.awt.Color(61, 61, 61));
        pnlHistorial.setForeground(new java.awt.Color(255, 255, 255));
        pnlHistorial.setLayout(new java.awt.BorderLayout(0, 8));

        pnlEstadisticas.setBackground(new java.awt.Color(61, 61, 61));
        pnlEstadisticas.setForeground(new java.awt.Color(64, 224, 208));
        pnlEstadisticas.setLayout(new java.awt.BorderLayout(0, 4));

        pnlTitulosHistorial.setLayout(new java.awt.GridLayout(2, 1, 0, 3));

        lblHistorial.setBackground(new java.awt.Color(0, 0, 128));
        lblHistorial.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblHistorial.setForeground(new java.awt.Color(0, 0, 128));
        lblHistorial.setText("Historial de pruebas");
        pnlTitulosHistorial.add(lblHistorial);

        lblTotales.setBackground(new java.awt.Color(0, 0, 128));
        lblTotales.setForeground(new java.awt.Color(64, 224, 208));
        lblTotales.setText("Pruebas registradas: 0");
        pnlTitulosHistorial.add(lblTotales);

        pnlEstadisticas.add(pnlTitulosHistorial, java.awt.BorderLayout.NORTH);

        barraComparables.setBackground(new java.awt.Color(61, 61, 61));
        barraComparables.setForeground(new java.awt.Color(64, 224, 208));
        barraComparables.setString("0 de 0 pruebas comparables");
        barraComparables.setStringPainted(true);
        pnlEstadisticas.add(barraComparables, java.awt.BorderLayout.CENTER);

        pnlHistorial.add(pnlEstadisticas, java.awt.BorderLayout.NORTH);

        tblPruebas.setBackground(new java.awt.Color(16, 35, 53));
        tblPruebas.setForeground(new java.awt.Color(255, 255, 255));
        tblPruebas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tipo", "Prueba", "Circuito", "Referencia (s)", "Prueba (s)", "Resumen"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPruebas.setFillsViewportHeight(true);
        tblPruebas.setRowHeight(24);
        scrollPruebas.setViewportView(tblPruebas);

        pnlHistorial.add(scrollPruebas, java.awt.BorderLayout.CENTER);

        pnlDetalle.setLayout(new java.awt.BorderLayout(0, 5));

        lblResumen.setBackground(new java.awt.Color(16, 35, 53));
        lblResumen.setForeground(new java.awt.Color(0, 0, 128));
        lblResumen.setText("Selecciona una prueba para ver el resumen.");
        pnlDetalle.add(lblResumen, java.awt.BorderLayout.CENTER);
        pnlDetalle.add(lblEstadoBitacora, java.awt.BorderLayout.SOUTH);

        pnlHistorial.add(pnlDetalle, java.awt.BorderLayout.SOUTH);

        pnlBitacora.add(pnlHistorial, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Bitácora", pnlBitacora);

        getContentPane().add(pestanas, java.awt.BorderLayout.CENTER);

        menuArchivo.setMnemonic('A');
        menuArchivo.setText("Archivo");

        mniGuardarBitacora.setText("Guardar bitácora (.dat)");
        menuArchivo.add(mniGuardarBitacora);

        mniCargarBitacora.setText("Cargar bitácora (.dat)");
        menuArchivo.add(mniCargarBitacora);

        mniExportarBitacora.setText("Exportar bitácora a CSV…");
        menuArchivo.add(mniExportarBitacora);
        menuArchivo.add(separadorSesiones);

        mniGuardarSesion.setText("Guardar sesión (.dat)");
        menuArchivo.add(mniGuardarSesion);

        mniCargarSesion.setText("Cargar sesión (.dat)");
        menuArchivo.add(mniCargarSesion);

        mniEscribirReglaje.setText("Escribir reglaje en CSV…");
        menuArchivo.add(mniEscribirReglaje);

        mniLeerReglaje.setText("Leer reglaje desde CSV…");
        menuArchivo.add(mniLeerReglaje);
        menuArchivo.add(separadorSalida);

        mniSalir.setText("Salir");
        menuArchivo.add(mniSalir);

        barraMenu.add(menuArchivo);

        menuGestion.setMnemonic('G');
        menuGestion.setText("Gestión");

        mniLimpiar.setText("Limpiar formulario");
        menuGestion.add(mniLimpiar);

        mniEliminar.setText("Eliminar seleccionado");
        menuGestion.add(mniEliminar);

        barraMenu.add(menuGestion);

        menuAyuda.setMnemonic('Y');
        menuAyuda.setText("Ayuda");

        mniAcercaDe.setText("Acerca de");
        menuAyuda.add(mniAcercaDe);

        barraMenu.add(menuAyuda);

        setJMenuBar(barraMenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        reglajes.generarPropuesta();
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void btnAplicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAplicarActionPerformed
        reglajes.aplicarPropuesta();
    }//GEN-LAST:event_btnAplicarActionPerformed

    private void btnRestablecerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestablecerActionPerformed
        reglajes.restablecer();
    }//GEN-LAST:event_btnRestablecerActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        bitacora.registrarPrueba();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        bitacora.modificarSeleccionado();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        bitacora.eliminarSeleccionado();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        bitacora.limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    javax.swing.JProgressBar barraComparables;
    javax.swing.JMenuBar barraMenu;
    javax.swing.JButton btnAplicar;
    javax.swing.JButton btnEliminar;
    javax.swing.JButton btnGenerar;
    javax.swing.JButton btnLimpiar;
    javax.swing.JButton btnModificar;
    javax.swing.JButton btnRegistrar;
    javax.swing.JButton btnRestablecer;
    javax.swing.JCheckBox chkComparables;
    javax.swing.JComboBox<modelo.Tuning.Area> cmbArea;
    javax.swing.JComboBox<modelo.Tuning.Track> cmbCircuito;
    javax.swing.JComboBox<modelo.Tuning.Track> cmbCircuitoPrueba;
    javax.swing.JComboBox<java.lang.Integer> cmbIntensidad;
    javax.swing.JComboBox<modelo.Tuning.Symptom> cmbSintoma;
    javax.swing.JPanel filaCircuitoPrueba;
    javax.swing.JPanel filaDistancia;
    javax.swing.JPanel filaNombre;
    javax.swing.JPanel filaReferencia;
    javax.swing.JPanel filaTemperatura;
    javax.swing.JPanel filaTiempo;
    javax.swing.JPanel filaVelocidad;
    javax.swing.ButtonGroup grupoTipo;
    javax.swing.JLabel lblAplicacion;
    javax.swing.JLabel lblCircuito;
    javax.swing.JLabel lblCircuitoPrueba;
    javax.swing.JLabel lblDistancia;
    javax.swing.JLabel lblEquipo;
    javax.swing.JLabel lblEstadoBitacora;
    javax.swing.JLabel lblEstadoReglajes;
    javax.swing.JLabel lblFeedback;
    javax.swing.JLabel lblHistorial;
    javax.swing.JLabel lblIntensidad;
    javax.swing.JLabel lblMonoplaza;
    javax.swing.JLabel lblNombre;
    javax.swing.JLabel lblNotas;
    javax.swing.JLabel lblPista;
    javax.swing.JLabel lblReferencia;
    javax.swing.JLabel lblRegistro;
    javax.swing.JLabel lblReglaje;
    javax.swing.JLabel lblResumen;
    javax.swing.JLabel lblSintoma;
    javax.swing.JLabel lblTemperatura;
    javax.swing.JLabel lblTiempo;
    javax.swing.JLabel lblTotales;
    javax.swing.JLabel lblVelocidad;
    javax.swing.JLabel lblZona;
    javax.swing.JMenu menuArchivo;
    javax.swing.JMenu menuAyuda;
    javax.swing.JMenu menuGestion;
    javax.swing.JMenuItem mniAcercaDe;
    javax.swing.JMenuItem mniCargarBitacora;
    javax.swing.JMenuItem mniCargarSesion;
    javax.swing.JMenuItem mniEliminar;
    javax.swing.JMenuItem mniEscribirReglaje;
    javax.swing.JMenuItem mniExportarBitacora;
    javax.swing.JMenuItem mniGuardarBitacora;
    javax.swing.JMenuItem mniGuardarSesion;
    javax.swing.JMenuItem mniLeerReglaje;
    javax.swing.JMenuItem mniLimpiar;
    javax.swing.JMenuItem mniSalir;
    javax.swing.JTabbedPane pestanas;
    javax.swing.JPanel pnlAccionesReglaje;
    javax.swing.JPanel pnlBitacora;
    javax.swing.JPanel pnlCabecera;
    javax.swing.JPanel pnlCamposFeedback;
    javax.swing.JPanel pnlControlesRegistro;
    javax.swing.JPanel pnlCrud;
    javax.swing.JPanel pnlDatosPrueba;
    javax.swing.JPanel pnlDetalle;
    javax.swing.JPanel pnlEstadisticas;
    javax.swing.JPanel pnlFeedback;
    javax.swing.JPanel pnlHistorial;
    javax.swing.JPanel pnlMapa;
    javax.swing.JPanel pnlMonoplaza;
    javax.swing.JPanel pnlPista;
    javax.swing.JPanel pnlRegistro;
    javax.swing.JPanel pnlReglajes;
    javax.swing.JPanel pnlTipos;
    javax.swing.JPanel pnlTitulosHistorial;
    javax.swing.JPanel pnlTrabajo;
    javax.swing.JPanel pnlValores;
    javax.swing.JPanel pnlZona;
    javax.swing.JRadioButton radAero;
    javax.swing.JRadioButton radFrenos;
    javax.swing.JRadioButton radLlantas;
    javax.swing.JScrollPane scrollPruebas;
    javax.swing.JScrollPane scrollReglajes;
    javax.swing.JPopupMenu.Separator separadorSalida;
    javax.swing.JPopupMenu.Separator separadorSesiones;
    javax.swing.JTable tblPruebas;
    javax.swing.JTable tblReglajes;
    javax.swing.JTextField txtDistancia;
    javax.swing.JTextField txtNombre;
    javax.swing.JTextField txtNotas;
    javax.swing.JTextField txtReferencia;
    javax.swing.JTextField txtTemperatura;
    javax.swing.JTextField txtTiempo;
    javax.swing.JTextField txtVelocidad;
    // End of variables declaration//GEN-END:variables
}

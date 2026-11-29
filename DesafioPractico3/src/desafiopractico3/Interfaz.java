/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafiopractico3;

/**
 *
 * @author Bryan Nuñez
 */
// Librerías awt
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Librerías swing
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

// Librerías de utilidad y fechas
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;

public class Interfaz {

    // Almacenamiento temporal mediante array
    private Empleado[] empleados;
    private int totalEmpleados;

    // Ventana principal y contenedor
    private JFrame frmInterfaz;
    private Container cntContenedor;

    // Paneles de organización
    private JPanel pnlSuperior;
    private JPanel pnlFormulario;
    private JPanel pnlBotones;
    private JScrollPane scrTabla;

    // Etiquetas
    private JLabel lblNombre, lblApellido, lblCedula, lblHijos;
    private JLabel lblTipoEmpleado, lblHoras, lblFechaIngreso, lblFechaFin, lblAntiguedad;

    // Campos de entrada y selección
    private JTextField txtNombre, txtApellido, txtCedula, txtHijos;
    private JComboBox<String> cmbTipoEmpleado;
    private JTextField txtHoras, txtFechaIngreso, txtFechaFin, txtAntiguedad;

    // Botones y tabla
    private JButton btnGuardar, btnLimpiar, btnEliminar;
    private JTable tblEmpleados;
    private DefaultTableModel modeloTabla;

    // Manejadores de eventos
    private ManejaEventosCombo oyeCombo;
    private ManejaEventosBoton oyeBoton;

    // Constructor de la clase
    public Interfaz() {
        empleados = new Empleado[50];
        totalEmpleados = 0;

        inicializarComponentes();
        insertarComponentes();
        configurarEventos();
        actualizarCamposPorTipo();

        frmInterfaz.setVisible(true);
    }

    private void inicializarComponentes() {
        // Instanciación de la ventana principal y paneles
        frmInterfaz = new JFrame("Registro de Empleados");
        pnlSuperior = new JPanel();
        pnlFormulario = new JPanel();
        pnlBotones = new JPanel();

        // Instanciación de etiquetas
        lblNombre = new JLabel("Nombre:");
        lblApellido = new JLabel("Apellido:");
        lblCedula = new JLabel("Cédula:");
        lblHijos = new JLabel("Cantidad de Hijos:");
        lblTipoEmpleado = new JLabel("Tipo de Empleado:");
        lblHoras = new JLabel("Horas Trabajadas (Mes):");
        lblFechaIngreso = new JLabel("Fecha Ingreso (AAAA-MM-DD):");
        lblFechaFin = new JLabel("Fecha Fin Contrato (AAAA-MM-DD):");
        lblAntiguedad = new JLabel("Antigüedad (Años):");

        // Instanciación de campos de texto y combo
        txtNombre = new JTextField(12);
        txtApellido = new JTextField(12);
        txtCedula = new JTextField(12);
        txtHijos = new JTextField(12);

        cmbTipoEmpleado = new JComboBox<>(new String[]{
                "Empleado por Hora",
                "Empleado Temporal",
                "Empleado de Planta Permanente"
        });

        txtHoras = new JTextField(12);
        txtFechaIngreso = new JTextField(12);
        txtFechaFin = new JTextField(12);
        txtAntiguedad = new JTextField(12);

        // Instanciación de botones
        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        btnEliminar = new JButton("Eliminar Seleccionado");

        // Instanciación del modelo y tabla
        String[] columnas = {
                "Cédula", "Nombre", "Apellido", "Hijos",
                "Tipo de Empleado", "Detalle Específico", "Sueldo (Bs.)"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblEmpleados = new JTable(modeloTabla);
        scrTabla = new JScrollPane(tblEmpleados);

        // Instanciación de manejadores de eventos
        oyeCombo = new ManejaEventosCombo();
        oyeBoton = new ManejaEventosBoton();
    }

    private void insertarComponentes() {
        // Contenedor principal del JFrame
        cntContenedor = frmInterfaz.getContentPane();
        cntContenedor.setLayout(new BorderLayout(10, 10));

        // Esquema del formulario
        pnlFormulario.setLayout(new GridLayout(5, 4, 8, 8));
        pnlFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Empleado"));

        pnlFormulario.add(lblNombre);
        pnlFormulario.add(txtNombre);
        pnlFormulario.add(lblApellido);
        pnlFormulario.add(txtApellido);

        pnlFormulario.add(lblCedula);
        pnlFormulario.add(txtCedula);
        pnlFormulario.add(lblHijos);
        pnlFormulario.add(txtHijos);

        pnlFormulario.add(lblTipoEmpleado);
        pnlFormulario.add(cmbTipoEmpleado);
        pnlFormulario.add(lblHoras);
        pnlFormulario.add(txtHoras);

        pnlFormulario.add(lblFechaIngreso);
        pnlFormulario.add(txtFechaIngreso);
        pnlFormulario.add(lblFechaFin);
        pnlFormulario.add(txtFechaFin);

        pnlFormulario.add(lblAntiguedad);
        pnlFormulario.add(txtAntiguedad);
        pnlFormulario.add(new JLabel(""));
        pnlFormulario.add(new JLabel(""));

        // Esquema del panel de botones
        pnlBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5));
        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnLimpiar);
        pnlBotones.add(btnEliminar);

        // Agrupación superior
        pnlSuperior.setLayout(new BorderLayout());
        pnlSuperior.add(pnlFormulario, BorderLayout.CENTER);
        pnlSuperior.add(pnlBotones, BorderLayout.SOUTH);

        // Borde del área de tabla
        scrTabla.setBorder(BorderFactory.createTitledBorder("Empleados Registrados"));

        // Inserción en contenedor principal
        cntContenedor.add(pnlSuperior, BorderLayout.NORTH);
        cntContenedor.add(scrTabla, BorderLayout.CENTER);

        // Configuración final de la ventana
        frmInterfaz.setSize(900, 560);
        frmInterfaz.setLocationRelativeTo(null);
        frmInterfaz.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Se registra los oyentes de eventos sobre el combo y los botones
    private void configurarEventos() {
        cmbTipoEmpleado.addActionListener(oyeCombo);
        btnGuardar.addActionListener(oyeBoton);
        btnLimpiar.addActionListener(oyeBoton);
        btnEliminar.addActionListener(oyeBoton);
    }

    // Clase interna para manejar eventos del combo de tipo de empleado
    private class ManejaEventosCombo implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Object fuente = e.getSource();
            if (fuente == cmbTipoEmpleado) {
                actualizarCamposPorTipo();
            }
        }
    }

    // Clase interna para manejar eventos de los botones
    private class ManejaEventosBoton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Object fuente = e.getSource();
            if (fuente == btnGuardar) {
                guardarEmpleado();
            } else if (fuente == btnLimpiar) {
                confirmarLimpiar();
            } else if (fuente == btnEliminar) {
                eliminarEmpleadoSeleccionado();
            }
        }
    }

    // Se habilita solo los campos que corresponden al tipo de empleado elegido y limpia los demás
    private void actualizarCamposPorTipo() {
        String tipo = (String) cmbTipoEmpleado.getSelectedItem();

        boolean esPorHora = "Empleado por Hora".equals(tipo);
        boolean esTemporal = "Empleado Temporal".equals(tipo);
        boolean esPermanente = "Empleado de Planta Permanente".equals(tipo);

        txtHoras.setEnabled(esPorHora);
        txtFechaIngreso.setEnabled(esTemporal);
        txtFechaFin.setEnabled(esTemporal);
        txtAntiguedad.setEnabled(esPermanente);

        if (!esPorHora) {
            txtHoras.setText("");
        }
        if (!esTemporal) {
            txtFechaIngreso.setText("");
            txtFechaFin.setText("");
        }
        if (!esPermanente) {
            txtAntiguedad.setText("");
        }
    }

    // Se pide una confirmación, valida los datos, guarda el empleado y actualiza la vista
    private void guardarEmpleado() {
        int opcion = JOptionPane.showConfirmDialog(
                frmInterfaz,
                "¿Desea guardar la información?",
                "Confirmar Guardado",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }
        
        // Intenta construir y registrar el empleado; si falla la conversión o validación, muestra un aviso
        try {
            Empleado nuevo = construirEmpleadoDesdeFormulario();
            agregarAlArray(nuevo);
            actualizarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(
                    frmInterfaz,
                    "Datos almacenados correctamente.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IllegalArgumentException | DateTimeParseException ex) {
            // Captura números inválidos, campos vacíos, fechas mal formadas o rangos incorrectos
            JOptionPane.showMessageDialog(
                    frmInterfaz,
                    "Error en los datos: " + ex.getMessage(),
                    "Validación",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Se lee y validan los campos del formulario para crear la subclase de Empleado correspondiente
    private Empleado construirEmpleadoDesdeFormulario() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String cedula = txtCedula.getText().trim();

        // Se verifican campos básicos obligatorios
        if (nombre.isEmpty() || apellido.isEmpty() || cedula.isEmpty()) {
            throw new IllegalArgumentException("Nombre, apellido y cédula son obligatorios.");
        }

        int hijos = Integer.parseInt(txtHijos.getText().trim());
        if (hijos < 0) {
            throw new IllegalArgumentException("La cantidad de hijos no puede ser negativa.");
        }

        String tipo = (String) cmbTipoEmpleado.getSelectedItem();

        // Se crea una instancia según el tipo seleccionado
        if ("Empleado por Hora".equals(tipo)) {
            int horas = Integer.parseInt(txtHoras.getText().trim());
            if (horas < 0) {
                throw new IllegalArgumentException("Las horas no pueden ser negativas.");
            }
            return new EmpleadoPorHora(nombre, apellido, cedula, hijos, horas);
        }

        if ("Empleado Temporal".equals(tipo)) {
            LocalDate ingreso = LocalDate.parse(txtFechaIngreso.getText().trim());
            LocalDate fin = LocalDate.parse(txtFechaFin.getText().trim());
            if (fin.isBefore(ingreso)) {
                throw new IllegalArgumentException("La fecha de fin no puede ser anterior al ingreso.");
            }
            return new EmpleadoTemporal(nombre, apellido, cedula, hijos, ingreso, fin);
        }

        int antiguedad = Integer.parseInt(txtAntiguedad.getText().trim());
        if (antiguedad < 0) {
            throw new IllegalArgumentException("La antigüedad no puede ser negativa.");
        }
        return new EmpleadoPermanente(nombre, apellido, cedula, hijos, antiguedad);
    }

    // Se agrega un empleado al array temporal, duplicando su tamaño si alcanza el límite
    private void agregarAlArray(Empleado emp) {
        if (totalEmpleados == empleados.length) {
            empleados = Arrays.copyOf(empleados, empleados.length * 2);
        }
        empleados[totalEmpleados++] = emp;
    }

    // Se vacía y vuelve a llenar el JTable con los registros actuales del array
    private void actualizarTabla() {
        modeloTabla.setRowCount(0);

        for (int i = 0; i < totalEmpleados; i++) {
            Empleado e = empleados[i];
            String detalle = obtenerDetalleEspecifico(e);

            modeloTabla.addRow(new Object[]{
                    e.getCedula(),
                    e.getNombre(),
                    e.getApellido(),
                    e.getCantidadHijos(),
                    e.getTipoEmpleado(),
                    detalle,
                    String.format("%.2f", e.calcularSueldo())
            });
        }
    }

    // Devuelve un texto resumen con los datos particulares de cada tipo de empleado
    private String obtenerDetalleEspecifico(Empleado e) {
        if (e instanceof EmpleadoPorHora eph) {
            return eph.getHorasTrabajadas() + " horas";
        }
        if (e instanceof EmpleadoTemporal et) {
            return "Ingreso: " + et.getFechaIngreso() + " | Fin: " + et.getFechaFinalizacionContrato();
        }
        if (e instanceof EmpleadoPermanente ep) {
            return ep.getAniosAntiguedad() + " años de antigüedad";
        }
        return "";
    }

    // Se solicita una confirmación antes de limpiar los campos del formulario
    private void confirmarLimpiar() {
        int opcion = JOptionPane.showConfirmDialog(
                frmInterfaz,
                "¿Está seguro de limpiar los datos?",
                "Confirmar Limpieza",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {
            limpiarFormulario();
        }
    }

    // Se restablecen todos los campos de texto y devuelve el combo a su primera opción
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtHijos.setText("");
        txtHoras.setText("");
        txtFechaIngreso.setText("");
        txtFechaFin.setText("");
        txtAntiguedad.setText("");
        cmbTipoEmpleado.setSelectedIndex(0);
        actualizarCamposPorTipo();
        txtNombre.requestFocus();
    }

    // Se elimina la fila seleccionada de la tabla y compacta el array de empleados
    private void eliminarEmpleadoSeleccionado() {
        int filaSeleccionada = tblEmpleados.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                    frmInterfaz,
                    "Seleccione un empleado en la tabla para eliminar.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Se desplazan los elementos posteriores una posición a la izquierda
        for (int i = filaSeleccionada; i < totalEmpleados - 1; i++) {
            empleados[i] = empleados[i + 1];
        }
        empleados[--totalEmpleados] = null;

        actualizarTabla();
    }
}

package Vistas;

import javax.swing.table.DefaultTableModel;
import Modelo.Alumno;
import Persistencia.AlumnoData;
import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

public class VistaAlumno extends JInternalFrame {

    private AlumnoData alumnoData;
    private JTable jTable2;
    private JTextField txtDni, txtNombre, txtApellido;
    private JSpinner spFechaNacimiento;
    private JButton btnAgregar, btnModificar, btnEliminar, btnMostrarTodos;

    public VistaAlumno() {
        super("Gestión de Alumnos", true, true, true, true);
        alumnoData = new AlumnoData();
        
        setSize(950, 650);
        setLocation(50, 50);
        
        crearComponentes();
        llenarTabla();
        
        setVisible(true);
    }

    private void crearComponentes() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

    
        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new BoxLayout(panelDatos, BoxLayout.X_AXIS));
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos del Alumno"));

        txtDni = new JTextField(8);
        txtNombre = new JTextField(15);
        txtApellido = new JTextField(15);
        spFechaNacimiento = new JSpinner(new javax.swing.SpinnerDateModel());

        panelDatos.add(new JLabel("DNI:"));
        panelDatos.add(Box.createHorizontalStrut(5));
        panelDatos.add(txtDni);
        
        panelDatos.add(Box.createHorizontalStrut(15));
        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(Box.createHorizontalStrut(5));
        panelDatos.add(txtNombre);
        
        panelDatos.add(Box.createHorizontalStrut(15));
        panelDatos.add(new JLabel("Apellido:"));
        panelDatos.add(Box.createHorizontalStrut(5));
        panelDatos.add(txtApellido);
        
        panelDatos.add(Box.createHorizontalStrut(15));
        panelDatos.add(new JLabel("Fecha Nac:"));
        panelDatos.add(Box.createHorizontalStrut(5));
        panelDatos.add(spFechaNacimiento);

        panelPrincipal.add(panelDatos);
        panelPrincipal.add(Box.createVerticalStrut(10));

  
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.X_AXIS));
        panelBotones.setBorder(BorderFactory.createTitledBorder("Operaciones ABMC"));

        btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarAlumno());

        btnModificar = new JButton("Modificar");
        btnModificar.addActionListener(e -> modificarAlumno());

        btnEliminar = new JButton("Eliminar (Baja Lógica)");
        btnEliminar.addActionListener(e -> eliminarAlumno());

        btnMostrarTodos = new JButton("Mostrar Todos");
        btnMostrarTodos.addActionListener(e -> llenarTabla());

        panelBotones.add(btnAgregar);
        panelBotones.add(Box.createHorizontalStrut(5));
        panelBotones.add(btnModificar);
        panelBotones.add(Box.createHorizontalStrut(5));
        panelBotones.add(btnEliminar);
        panelBotones.add(Box.createHorizontalStrut(5));
        panelBotones.add(btnMostrarTodos);
        panelBotones.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelBotones);
        panelPrincipal.add(Box.createVerticalStrut(10));


        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(new BoxLayout(panelTabla, BoxLayout.Y_AXIS));
        panelTabla.setBorder(BorderFactory.createTitledBorder("Lista de Alumnos"));

        jTable2 = new JTable(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "NOMBRE", "APELLIDO", "DNI", "FECHA DE NACIMIENTO"}
        ) {
            Class[] types = new Class[]{
                java.lang.Integer.class, java.lang.String.class, 
                java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean[]{false, false, false, false, false};

            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });

        jTable2.getSelectionModel().addListSelectionListener(e -> cargarDatosTabla());
        JScrollPane jScrollPane2 = new JScrollPane(jTable2);
        jScrollPane2.setPreferredSize(new java.awt.Dimension(900, 250));

        panelTabla.add(jScrollPane2);
        panelPrincipal.add(panelTabla);

        setContentPane(new JScrollPane(panelPrincipal));
    }

    private void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) jTable2.getModel();
        modelo.setRowCount(0);

        List<Alumno> alumnos = alumnoData.listarAlumnos();
        for (Alumno a : alumnos) {
            modelo.addRow(new Object[]{
                a.getId_alumno(),
                a.getNombre_alumno(),
                a.getApellido(),
                a.getDni(),
                a.getFechaNacimiento()
            });
        }
    }

    private void cargarDatosTabla() {
        int fila = jTable2.getSelectedRow();
        if (fila != -1) {
            txtDni.setText(jTable2.getValueAt(fila, 3).toString());
            txtNombre.setText(jTable2.getValueAt(fila, 1).toString());
            txtApellido.setText(jTable2.getValueAt(fila, 2).toString());
        }
    }

    private void agregarAlumno() {
        if (validarCampos()) {
            try {
                int dni = Integer.parseInt(txtDni.getText());
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                LocalDate fecha = new java.sql.Date(
                    ((java.util.Date) spFechaNacimiento.getValue()).getTime()
                ).toLocalDate();
//continuar
                Alumno alumno = new Alumno(dni, apellido, nombre, fecha, true);
                alumnoData.guardarAlumno(alumno);
                
                limpiarCampos();
                llenarTabla();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "DNI debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void modificarAlumno() {
        int fila = jTable2.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un alumno de la tabla", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (validarCampos()) {
            try {
                int id = (int) jTable2.getValueAt(fila, 0);
                int dni = Integer.parseInt(txtDni.getText());
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                LocalDate fecha = new java.sql.Date(
                    ((java.util.Date) spFechaNacimiento.getValue()).getTime()
                ).toLocalDate();

                Alumno alumno = new Alumno(id, dni, apellido, nombre, fecha, true);
                alumnoData.modificarAlumno(alumno);
                //lo que falta
                limpiarCampos();
                llenarTabla();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "DNI debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarAlumno() {
        int fila = jTable2.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un alumno de la tabla", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) jTable2.getValueAt(fila, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de que desea dar de baja este alumno?", 
            "Confirmación", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            alumnoData.eliminarAlumno(id);
            limpiarCampos();
            llenarTabla();
        }
    }

    private void limpiarCampos() {
        txtDni.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        spFechaNacimiento.setValue(new java.util.Date());
        jTable2.clearSelection();
    }

    private boolean validarCampos() {
        if (txtDni.getText().trim().isEmpty() || 
            txtNombre.getText().trim().isEmpty() || 
            txtApellido.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
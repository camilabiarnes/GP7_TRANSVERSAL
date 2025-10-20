package Vistas;

import Modelo.Materia;
import Persistencia.MateriaData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class VistaMateria extends JInternalFrame {

    private MateriaData materiaData;
    private JTable tablaMaterias;
    private JTextField txtNombre, txtAnio;
    private JButton btnAgregar, btnModificar, btnEliminar, btnMostrarTodos;

    public VistaMateria() {
        super("Gestión de Materias", true, true, true, true);
        materiaData = new MateriaData();
        
        setSize(950, 650);
        setLocation(100, 100);
        
        crearComponentes();
        llenarTabla();
        
        setVisible(true);
    }

    private void crearComponentes() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));


        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new BoxLayout(panelDatos, BoxLayout.X_AXIS));
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos de la Materia"));

        txtNombre = new JTextField(25);
        txtAnio = new JTextField(3);

        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(Box.createHorizontalStrut(5));
        panelDatos.add(txtNombre);
        
        panelDatos.add(Box.createHorizontalStrut(20));
        panelDatos.add(new JLabel("Año:"));
        panelDatos.add(Box.createHorizontalStrut(5));
        panelDatos.add(txtAnio);
        panelDatos.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelDatos);
        panelPrincipal.add(Box.createVerticalStrut(10));


        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.X_AXIS));
        panelBotones.setBorder(BorderFactory.createTitledBorder("Operaciones ABMC"));

        btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarMateria());

        btnModificar = new JButton("Modificar");
        btnModificar.addActionListener(e -> modificarMateria());

        btnEliminar = new JButton("Eliminar (Baja Lógica)");
        btnEliminar.addActionListener(e -> eliminarMateria());

        btnMostrarTodos = new JButton("Mostrar Todas");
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
        panelTabla.setBorder(BorderFactory.createTitledBorder("Lista de Materias"));

        tablaMaterias = new JTable(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Nombre", "Año"}
        ) {
            Class[] types = new Class[]{
                java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean[]{false, false, false};

            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });

        tablaMaterias.getSelectionModel().addListSelectionListener(e -> cargarDatosTabla());
        JScrollPane scrollPane = new JScrollPane(tablaMaterias);
        scrollPane.setPreferredSize(new java.awt.Dimension(900, 250));

        panelTabla.add(scrollPane);
        panelPrincipal.add(panelTabla);

        setContentPane(new JScrollPane(panelPrincipal));
    }

    private void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tablaMaterias.getModel();
        modelo.setRowCount(0);

        List<Materia> materias = materiaData.obtenerMaterias();
        for (Materia m : materias) {
            modelo.addRow(new Object[]{
                m.getId_materia(),
                m.getNombre_materia(),
                m.getAnio_materia()
            });
        }
    }

    private void cargarDatosTabla() {
        int fila = tablaMaterias.getSelectedRow();
        if (fila != -1) {
            txtNombre.setText(tablaMaterias.getValueAt(fila, 1).toString());
            txtAnio.setText(tablaMaterias.getValueAt(fila, 2).toString());
        }
    }

    private void agregarMateria() {
        if (validarCampos()) {
            try {
                String nombre = txtNombre.getText();
                int anio = Integer.parseInt(txtAnio.getText());

                Materia materia = new Materia(nombre, anio, true);
                materiaData.guardarMateria(materia);
                
                limpiarCampos();
                llenarTabla();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Año debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void modificarMateria() {
        int fila = tablaMaterias.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una materia de la tabla", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (validarCampos()) {
            try {
                int id = (int) tablaMaterias.getValueAt(fila, 0);
                String nombre = txtNombre.getText();
                int anio = Integer.parseInt(txtAnio.getText());

                Materia materia = new Materia(id, nombre, anio, true);
                materiaData.modificarMateria(materia);
                
                limpiarCampos();
                llenarTabla();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Año debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarMateria() {
        int fila = tablaMaterias.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una materia de la tabla", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tablaMaterias.getValueAt(fila, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de que desea dar de baja esta materia?", 
            "Confirmación", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            materiaData.eliminarMateria(id);
            limpiarCampos();
            llenarTabla();
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtAnio.setText("");
        tablaMaterias.clearSelection();
    }

    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty() || txtAnio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
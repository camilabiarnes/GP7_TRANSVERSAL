package Vistas;

import Modelo.Alumno;
import Modelo.Inscripcion;
import Modelo.Materia;
import Persistencia.AlumnoData;
import Persistencia.InscripcionData;
import Persistencia.MateriaData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class VistaAlumnosPorMateria extends JInternalFrame {

    private AlumnoData alumnoData;
    private InscripcionData inscripcionData;
    private MateriaData materiaData;
    private JComboBox<String> cmbMaterias;
    private JTable tablaAlumnos;
    private JButton btnMostrar;
    private List<Materia> materias;

    public VistaAlumnosPorMateria() {
        super("Listar Alumnos por Materia", true, true, true, true);
        
        alumnoData = new AlumnoData();
        inscripcionData = new InscripcionData();
        materiaData = new MateriaData();
        
        setSize(950, 650);
        setLocation(300, 300);
        
        crearComponentes();
        cargarMaterias();
        
        setVisible(true);
    }

    private void crearComponentes() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

  
        JPanel panelMateria = new JPanel();
        panelMateria.setLayout(new BoxLayout(panelMateria, BoxLayout.X_AXIS));
        panelMateria.setBorder(BorderFactory.createTitledBorder("Seleccionar Materia"));

        cmbMaterias = new JComboBox<>();

        btnMostrar = new JButton("Mostrar Alumnos");
        btnMostrar.addActionListener(e -> mostrarAlumnos());

        panelMateria.add(new JLabel("Materia:"));
        panelMateria.add(Box.createHorizontalStrut(10));
        panelMateria.add(cmbMaterias);
        panelMateria.add(Box.createHorizontalStrut(20));
        panelMateria.add(btnMostrar);
        panelMateria.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelMateria);
        panelPrincipal.add(Box.createVerticalStrut(10));


        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(new BoxLayout(panelTabla, BoxLayout.Y_AXIS));
        panelTabla.setBorder(BorderFactory.createTitledBorder("Alumnos Inscriptos"));

        tablaAlumnos = new JTable(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID Alumno", "DNI", "Apellido", "Nombre", "Nota"}
        ) {
            Class[] types = new Class[]{
                java.lang.Integer.class, java.lang.Integer.class, 
                java.lang.String.class, java.lang.String.class, java.lang.Float.class
            };
            boolean[] canEdit = new boolean[]{false, false, false, false, false};

            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaAlumnos);
        scrollPane.setPreferredSize(new java.awt.Dimension(900, 350));

        panelTabla.add(scrollPane);
        panelPrincipal.add(panelTabla);

        setContentPane(new JScrollPane(panelPrincipal));
    }

    private void cargarMaterias() {
        materias = materiaData.obtenerMaterias();
        cmbMaterias.removeAllItems();
        for (Materia m : materias) {
            cmbMaterias.addItem(m.getId_materia() + " - " + m.getNombre_materia() + " (Año: " + m.getAnio_materia() + ")");
        }
    }
//seguir con esto
    private void mostrarAlumnos() {
        if (cmbMaterias.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay materias disponibles", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idMateria = materias.get(cmbMaterias.getSelectedIndex()).getId_materia();
        List<Inscripcion> inscripciones = inscripcionData.listarInscripcionesPorMateria(idMateria);

        DefaultTableModel modelo = (DefaultTableModel) tablaAlumnos.getModel();
        modelo.setRowCount(0);

        if (inscripciones.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Esta materia no tiene alumnos inscriptos", 
                "Información", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (Inscripcion i : inscripciones) {
            Alumno a = alumnoData.buscarAlumnoPorId(i.getIdAlumno());
            if (a != null) {
                modelo.addRow(new Object[]{
                    a.getId_alumno(),
                    a.getDni(),
                    a.getApellido(),
                    a.getNombre_alumno(),
                    i.getNota()
                });
            }
        }

        JOptionPane.showMessageDialog(this, 
            "Se encontraron " + inscripciones.size() + " alumnos inscriptos", 
            "Información", JOptionPane.INFORMATION_MESSAGE);
    }
}
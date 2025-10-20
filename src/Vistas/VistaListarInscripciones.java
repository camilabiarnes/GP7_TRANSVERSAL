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

public class VistaListarInscripciones extends JInternalFrame {

    private AlumnoData alumnoData;
    private InscripcionData inscripcionData;
    private MateriaData materiaData;
    private JComboBox<String> cmbAlumnos;
    private JTable tablaInscripciones;
    private JButton btnMostrar;
    private List<Alumno> alumnos;

    public VistaListarInscripciones() {
        super("Listar Inscripciones", true, true, true, true);
        
        alumnoData = new AlumnoData();
        inscripcionData = new InscripcionData();
        materiaData = new MateriaData();
        
        setSize(950, 650);
        setLocation(250, 250);
        
        crearComponentes();
        cargarAlumnos();
        
        setVisible(true);
    }

    private void crearComponentes() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

 
        JPanel panelAlumno = new JPanel();
        panelAlumno.setLayout(new BoxLayout(panelAlumno, BoxLayout.X_AXIS));
        panelAlumno.setBorder(BorderFactory.createTitledBorder("Seleccionar Alumno"));

        cmbAlumnos = new JComboBox<>();

        btnMostrar = new JButton("Mostrar Inscripciones");
        btnMostrar.addActionListener(e -> mostrarInscripciones());

        panelAlumno.add(new JLabel("Alumno:"));
        panelAlumno.add(Box.createHorizontalStrut(10));
        panelAlumno.add(cmbAlumnos);
        panelAlumno.add(Box.createHorizontalStrut(20));
        panelAlumno.add(btnMostrar);
        panelAlumno.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelAlumno);
        panelPrincipal.add(Box.createVerticalStrut(10));

 
        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(new BoxLayout(panelTabla, BoxLayout.Y_AXIS));
        panelTabla.setBorder(BorderFactory.createTitledBorder("Inscripciones del Alumno"));

        tablaInscripciones = new JTable(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID Inscripción", "ID Materia", "Nombre Materia", "Año", "Nota"}
        ) {
            Class[] types = new Class[]{
                java.lang.Integer.class, java.lang.Integer.class, 
                java.lang.String.class, java.lang.Integer.class, java.lang.Float.class
            };
            boolean[] canEdit = new boolean[]{false, false, false, false, false};

            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaInscripciones);
        scrollPane.setPreferredSize(new java.awt.Dimension(900, 350));

        panelTabla.add(scrollPane);
        panelPrincipal.add(panelTabla);

        setContentPane(new JScrollPane(panelPrincipal));
    }

    private void cargarAlumnos() {
        alumnos = alumnoData.listarAlumnos();
        cmbAlumnos.removeAllItems();
        for (Alumno a : alumnos) {
            cmbAlumnos.addItem(a.getId_alumno() + " - " + a.getNombre_alumno() + " " + a.getApellido());
        }
    }

    private void mostrarInscripciones() {
        if (cmbAlumnos.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay alumnos disponibles", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idAlumno = alumnos.get(cmbAlumnos.getSelectedIndex()).getId_alumno();
        List<Inscripcion> inscripciones = inscripcionData.listarInscripcionesPorAlumno(idAlumno);

        DefaultTableModel modelo = (DefaultTableModel) tablaInscripciones.getModel();
        modelo.setRowCount(0);

        if (inscripciones.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Este alumno no tiene inscripciones", 
                "Información", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (Inscripcion i : inscripciones) {
            Materia m = materiaData.buscarMateriaPorId(i.getIdMateria());
            if (m != null) {
                modelo.addRow(new Object[]{
                    i.getId_inscripcion(),
                    i.getIdMateria(),
                    m.getNombre_materia(),
                    m.getAnio_materia(),
                    i.getNota()
                });
            }
        }

        JOptionPane.showMessageDialog(this, 
            "Se encontraron " + inscripciones.size() + " inscripciones", 
            "Información", JOptionPane.INFORMATION_MESSAGE);
    }
}
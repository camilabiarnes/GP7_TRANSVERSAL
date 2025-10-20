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

public class VistaCargaNotas extends JInternalFrame {

    private AlumnoData alumnoData;
    private InscripcionData inscripcionData;
    private MateriaData materiaData;
    private JComboBox<String> cmbAlumnos;
    private JTable tablaInscripciones;
    private JTextField txtNota;
    private JButton btnCargarNota, btnActualizar;
    private List<Alumno> alumnos;

    public VistaCargaNotas() {
        super("Carga de Notas", true, true, true, true);
        
        alumnoData = new AlumnoData();
        inscripcionData = new InscripcionData();
        materiaData = new MateriaData();
        
        setSize(950, 650);
        setLocation(200, 200);
        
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
        cmbAlumnos.addActionListener(e -> cargarInscripciones());

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarInscripciones());

        panelAlumno.add(new JLabel("Alumno:"));
        panelAlumno.add(Box.createHorizontalStrut(10));
        panelAlumno.add(cmbAlumnos);
        panelAlumno.add(Box.createHorizontalStrut(10));
        panelAlumno.add(btnActualizar);
        panelAlumno.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelAlumno);
        panelPrincipal.add(Box.createVerticalStrut(10));

        JPanel panelNota = new JPanel();
        panelNota.setLayout(new BoxLayout(panelNota, BoxLayout.X_AXIS));
        panelNota.setBorder(BorderFactory.createTitledBorder("Cargar Nota"));

        txtNota = new JTextField(5);

        btnCargarNota = new JButton("Cargar Nota");
        btnCargarNota.addActionListener(e -> cargarNota());
//terminar!!!
        panelNota.add(new JLabel("Nota (0-10):"));
        panelNota.add(Box.createHorizontalStrut(10));
        panelNota.add(txtNota);
        panelNota.add(Box.createHorizontalStrut(20));
        panelNota.add(btnCargarNota);
        panelNota.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelNota);
        panelPrincipal.add(Box.createVerticalStrut(10));

        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(new BoxLayout(panelTabla, BoxLayout.Y_AXIS));
        panelTabla.setBorder(BorderFactory.createTitledBorder("Inscripciones del Alumno"));

        tablaInscripciones = new JTable(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID Inscripción", "Materia", "Año Materia", "Año Lectivo", "Nota Actual"}
        ) {
            Class[] types = new Class[]{
                java.lang.Integer.class, java.lang.String.class, 
                java.lang.Integer.class, java.lang.Integer.class, java.lang.Float.class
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
        scrollPane.setPreferredSize(new java.awt.Dimension(900, 300));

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
//terminar esto
    private void cargarInscripciones() {
        if (cmbAlumnos.getItemCount() == 0) return;

        int idAlumno = alumnos.get(cmbAlumnos.getSelectedIndex()).getId_alumno();
        List<Inscripcion> inscripciones = inscripcionData.listarInscripcionesPorAlumno(idAlumno);

        DefaultTableModel modelo = (DefaultTableModel) tablaInscripciones.getModel();
        modelo.setRowCount(0);

        for (Inscripcion i : inscripciones) {
            Materia m = materiaData.buscarMateriaPorId(i.getIdMateria());
            if (m != null) {
                modelo.addRow(new Object[]{
                    i.getId_inscripcion(),
                    m.getNombre_materia(),
                    m.getAnio_materia(),
                    i.getAnioLectivo(),
                    i.getNota()
                });
            }
        }
    }

    private void cargarNota() {
        int fila = tablaInscripciones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una inscripción", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (txtNota.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una nota", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            float nota = Float.parseFloat(txtNota.getText());
            
            if (nota < 0 || nota > 10) {
                JOptionPane.showMessageDialog(this, "La nota debe estar entre 0 y 10", 
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int idInscripcion = (int) tablaInscripciones.getValueAt(fila, 0);
            Inscripcion inscripcion = inscripcionData.buscarInscripcionPorId(idInscripcion);

            if (inscripcion != null) {
                inscripcion.setNota(nota);
                inscripcionData.modificarInscripcion(inscripcion);
                
                JOptionPane.showMessageDialog(this, "Nota cargada exitosamente", 
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                txtNota.setText("");
                cargarInscripciones();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
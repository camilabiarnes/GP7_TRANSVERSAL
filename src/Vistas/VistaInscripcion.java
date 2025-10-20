package Vistas;

import Modelo.Alumno;
import Modelo.Materia;
import Modelo.Inscripcion;
import Persistencia.AlumnoData;
import Persistencia.MateriaData;
import Persistencia.InscripcionData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.time.Year;

public class VistaInscripcion extends JInternalFrame {

    private AlumnoData alumnoData;
    private MateriaData materiaData;
    private InscripcionData inscripcionData;
    private JComboBox<String> cmbAlumnos;
    private JComboBox<String> cmbMaterias;
    private JComboBox<Integer> cmbAnioLectivo;
    private JRadioButton rbInscriptas, rbNoInscriptas;
    private JTable tablaInscripciones;
    private JButton btnInscribir, btnAnularInscripcion;
    private List<Alumno> alumnos;
    private List<Materia> materias;

    public VistaInscripcion() {
        super("Gestión de Inscripciones", true, true, true, true);
        
        alumnoData = new AlumnoData();
        materiaData = new MateriaData();
        inscripcionData = new InscripcionData();
        
        setSize(950, 650);
        setLocation(150, 150);
        
        crearComponentes();
        cargarAlumnos();
        cargarMaterias();
        
        setVisible(true);
    }

    private void crearComponentes() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

        JPanel panelAlumno = new JPanel();
        panelAlumno.setLayout(new BoxLayout(panelAlumno, BoxLayout.X_AXIS));
        panelAlumno.setBorder(BorderFactory.createTitledBorder("Seleccionar Alumno"));

        cmbAlumnos = new JComboBox<>();
        cmbAlumnos.addActionListener(e -> actualizarTabla());

        panelAlumno.add(new JLabel("Alumno:"));
        panelAlumno.add(Box.createHorizontalStrut(10));
        panelAlumno.add(cmbAlumnos);
        panelAlumno.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelAlumno);
        panelPrincipal.add(Box.createVerticalStrut(10));

        JPanel panelFiltro = new JPanel();
        panelFiltro.setLayout(new BoxLayout(panelFiltro, BoxLayout.X_AXIS));
        panelFiltro.setBorder(BorderFactory.createTitledBorder("Filtrar Materias"));

        rbInscriptas = new JRadioButton("Materias Inscriptas", true);
        rbNoInscriptas = new JRadioButton("Materias No Inscriptas");
        
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbInscriptas);
        grupo.add(rbNoInscriptas);
        
        rbInscriptas.addActionListener(e -> actualizarTabla());
        rbNoInscriptas.addActionListener(e -> actualizarTabla());

        panelFiltro.add(rbInscriptas);
        panelFiltro.add(Box.createHorizontalStrut(20));
        panelFiltro.add(rbNoInscriptas);
        panelFiltro.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelFiltro);
        panelPrincipal.add(Box.createVerticalStrut(10));

        JPanel panelMateria = new JPanel();
        panelMateria.setLayout(new BoxLayout(panelMateria, BoxLayout.X_AXIS));
        panelMateria.setBorder(BorderFactory.createTitledBorder("Operaciones"));

        cmbMaterias = new JComboBox<>();
        
        cmbAnioLectivo = new JComboBox<>();
        int anioActual = Year.now().getValue();
        for (int i = anioActual - 2; i <= anioActual + 1; i++) {
            cmbAnioLectivo.addItem(i);
        }
        cmbAnioLectivo.setSelectedItem(anioActual);

        btnInscribir = new JButton("Inscribir");
        btnInscribir.addActionListener(e -> inscribir());

        btnAnularInscripcion = new JButton("Anular Inscripción");
        btnAnularInscripcion.addActionListener(e -> anularInscripcion());

        panelMateria.add(new JLabel("Materia:"));
        panelMateria.add(Box.createHorizontalStrut(10));
        panelMateria.add(cmbMaterias);
        panelMateria.add(Box.createHorizontalStrut(20));
        panelMateria.add(new JLabel("Año:"));
        panelMateria.add(Box.createHorizontalStrut(10));
        panelMateria.add(cmbAnioLectivo);
        panelMateria.add(Box.createHorizontalStrut(20));
        panelMateria.add(btnInscribir);
        panelMateria.add(Box.createHorizontalStrut(10));
        panelMateria.add(btnAnularInscripcion);
        panelMateria.add(Box.createHorizontalGlue());

        panelPrincipal.add(panelMateria);
        panelPrincipal.add(Box.createVerticalStrut(10));

        JPanel panelTabla = new JPanel();
        panelTabla.setLayout(new BoxLayout(panelTabla, BoxLayout.Y_AXIS));
        panelTabla.setBorder(BorderFactory.createTitledBorder("Inscripciones del Alumno"));

        tablaInscripciones = new JTable(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID Inscripción", "ID Materia", "Nombre Materia", "Año Materia", "Año Lectivo", "Nota"}
        ) {
            Class[] types = new Class[]{
                java.lang.Integer.class, java.lang.Integer.class, 
                java.lang.String.class, java.lang.Integer.class, 
                java.lang.Integer.class, java.lang.Float.class
            };
            boolean[] canEdit = new boolean[]{false, false, false, false, false, false};

            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaInscripciones);
        scrollPane.setPreferredSize(new java.awt.Dimension(900, 250));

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

    private void cargarMaterias() {
        materias = materiaData.obtenerMaterias();
        cmbMaterias.removeAllItems();
        for (Materia m : materias) {
            cmbMaterias.addItem(m.getId_materia() + " - " + m.getNombre_materia());
        }
    }

    private void actualizarTabla() {
        if (cmbAlumnos.getItemCount() == 0) return;

        int idAlumno = alumnos.get(cmbAlumnos.getSelectedIndex()).getId_alumno();
        List<Inscripcion> inscripciones = inscripcionData.listarInscripcionesPorAlumno(idAlumno);

        DefaultTableModel modelo = (DefaultTableModel) tablaInscripciones.getModel();
        modelo.setRowCount(0);

        if (rbInscriptas.isSelected()) {
            for (Inscripcion i : inscripciones) {
                Materia m = materiaData.buscarMateriaPorId(i.getIdMateria());
                if (m != null) {
                    modelo.addRow(new Object[]{
                        i.getId_inscripcion(),
                        i.getIdMateria(),
                        m.getNombre_materia(),
                        m.getAnio_materia(),
                        i.getAnioLectivo(),
                        i.getNota()
                    });
                }
            }
        } else {
            for (Materia m : materias) {
                boolean inscripta = inscripciones.stream()
                    .anyMatch(i -> i.getIdMateria() == m.getId_materia());
                
                if (!inscripta) {
                    modelo.addRow(new Object[]{
                        -1,
                        m.getId_materia(),
                        m.getNombre_materia(),
                        m.getAnio_materia(),
                        0,
                        0f
                    });
                }
            }
        }
    }

    private void inscribir() {
        if (cmbAlumnos.getItemCount() == 0 || cmbMaterias.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay alumnos o materias disponibles", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idAlumno = alumnos.get(cmbAlumnos.getSelectedIndex()).getId_alumno();
        int idMateria = materias.get(cmbMaterias.getSelectedIndex()).getId_materia();
        int anioLectivo = (Integer) cmbAnioLectivo.getSelectedItem();

        if (inscripcionData.existeInscripcion(idAlumno, idMateria, anioLectivo)) {
            JOptionPane.showMessageDialog(this, 
                "El alumno ya está inscripto en esta materia para el año " + anioLectivo, 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Inscripcion nuevaInscripcion = new Inscripcion(idAlumno, idMateria, anioLectivo, 0f);
        inscripcionData.guardarInscripcion(nuevaInscripcion);
        
        JOptionPane.showMessageDialog(this, "Alumno inscripto exitosamente", 
            "Éxito", JOptionPane.INFORMATION_MESSAGE);
        
        actualizarTabla();
    }

    private void anularInscripcion() {
        int fila = tablaInscripciones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una inscripción", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idInscripcion = (int) tablaInscripciones.getValueAt(fila, 0);
        
        if (idInscripcion == -1) {
            JOptionPane.showMessageDialog(this, "No puede anular una inscripción que no existe", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de anular esta inscripción?", 
            "Confirmación", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            inscripcionData.eliminarInscripcion(idInscripcion);
            JOptionPane.showMessageDialog(this, "Inscripción anulada exitosamente", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
        }
    }
}
package Persistencia;

import Modelo.Inscripcion;
import Modelo.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class InscripcionData {
    private Connection conect = null;

    public InscripcionData() {
        conect = Conexion.getConexion();
    }

    public void guardarInscripcion(Inscripcion inscripcion) {
       
        String sql = "INSERT INTO inscripcion (idAlumno, idMateria, anio_lectivo, nota) "
                + "VALUES(?, ?, ?, ?)";
        try {
            PreparedStatement ps = conect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            ps.setInt(1, inscripcion.getIdAlumno());
            ps.setInt(2, inscripcion.getIdMateria());
            ps.setInt(3, inscripcion.getAnioLectivo());  // ⭐ NUEVO
            ps.setFloat(4, inscripcion.getNota());
            
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            
            if (rs.next()) {
                inscripcion.setId_inscripcion(rs.getInt(1));
                JOptionPane.showMessageDialog(null, "Inscripción agregada exitosamente");
            }

            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Inscripción: " + ex.getMessage());
        }
    }

    public void modificarInscripcion(Inscripcion inscripcion) {
        
        String sql = "UPDATE inscripcion SET idAlumno = ?, idMateria = ?, anio_lectivo = ?, nota = ? "
                + "WHERE id_inscripcion = ?";
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            
            ps.setInt(1, inscripcion.getIdAlumno());
            ps.setInt(2, inscripcion.getIdMateria());
            ps.setInt(3, inscripcion.getAnioLectivo()); 
            ps.setFloat(4, inscripcion.getNota());
            ps.setInt(5, inscripcion.getId_inscripcion());
            
            int exito = ps.executeUpdate();
            
            if (exito == 1) {
                JOptionPane.showMessageDialog(null, "Inscripción modificada exitosamente");
            }
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Inscripción: " + ex.getMessage());
        }
    }

    public void eliminarInscripcion(int id_inscripcion) {
        String sql = "DELETE FROM inscripcion WHERE id_inscripcion = ?";
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ps.setInt(1, id_inscripcion);
            
            int exito = ps.executeUpdate();
            
            if (exito == 1) {
                JOptionPane.showMessageDialog(null, "Inscripción eliminada exitosamente");
            }
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Inscripción: " + ex.getMessage());
        }
    }

    public Inscripcion buscarInscripcionPorId(int id_inscripcion) {
     
        String sql = "SELECT id_inscripcion, idAlumno, idMateria, anio_lectivo, nota "
                + "FROM inscripcion WHERE id_inscripcion = ?";
        Inscripcion inscripcion = null;
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ps.setInt(1, id_inscripcion);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                inscripcion = new Inscripcion();
                inscripcion.setId_inscripcion(rs.getInt("id_inscripcion"));
                inscripcion.setIdAlumno(rs.getInt("idAlumno"));
                inscripcion.setIdMateria(rs.getInt("idMateria"));
                inscripcion.setAnioLectivo(rs.getInt("anio_lectivo"));  
                inscripcion.setNota(rs.getFloat("nota"));
            } else {
                JOptionPane.showMessageDialog(null, "No existe la inscripción buscada");
            }
            ps.close();
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Inscripción: " + ex.getMessage());
        }   
        return inscripcion;
    }

    public List<Inscripcion> listarInscripciones() {
      
        String sql = "SELECT id_inscripcion, idAlumno, idMateria, anio_lectivo, nota FROM inscripcion";
        ArrayList<Inscripcion> inscripciones = new ArrayList<>();
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Inscripcion inscripcion = new Inscripcion();
                inscripcion.setId_inscripcion(rs.getInt("id_inscripcion"));
                inscripcion.setIdAlumno(rs.getInt("idAlumno"));
                inscripcion.setIdMateria(rs.getInt("idMateria"));
                inscripcion.setAnioLectivo(rs.getInt("anio_lectivo")); 
                inscripcion.setNota(rs.getFloat("nota"));
                
                inscripciones.add(inscripcion);
            }    
            ps.close();
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Inscripción: " + ex.getMessage());
        }   
        return inscripciones;
    }

    public List<Inscripcion> listarInscripcionesPorAlumno(int id_alumno) {
      
        String sql = "SELECT id_inscripcion, idAlumno, idMateria, anio_lectivo, nota "
                + "FROM inscripcion WHERE idAlumno = ?";
        ArrayList<Inscripcion> inscripciones = new ArrayList<>();
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ps.setInt(1, id_alumno);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Inscripcion inscripcion = new Inscripcion();
                inscripcion.setId_inscripcion(rs.getInt("id_inscripcion"));
                inscripcion.setIdAlumno(rs.getInt("idAlumno"));
                inscripcion.setIdMateria(rs.getInt("idMateria"));
                inscripcion.setAnioLectivo(rs.getInt("anio_lectivo")); 
                inscripcion.setNota(rs.getFloat("nota"));
                
                inscripciones.add(inscripcion);
            }    
            ps.close();
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Inscripción: " + ex.getMessage());
        }   
        return inscripciones;
    }

    public List<Inscripcion> listarInscripcionesPorMateria(int id_materia) {
    
        String sql = "SELECT id_inscripcion, idAlumno, idMateria, anio_lectivo, nota "
                + "FROM inscripcion WHERE idMateria = ?";
        ArrayList<Inscripcion> inscripciones = new ArrayList<>();
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ps.setInt(1, id_materia);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Inscripcion inscripcion = new Inscripcion();
                inscripcion.setId_inscripcion(rs.getInt("id_inscripcion"));
                inscripcion.setIdAlumno(rs.getInt("idAlumno"));
                inscripcion.setIdMateria(rs.getInt("idMateria"));
                inscripcion.setAnioLectivo(rs.getInt("anio_lectivo")); 
                inscripcion.setNota(rs.getFloat("nota"));
                
                inscripciones.add(inscripcion);
            }    
            ps.close();
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Inscripción: " + ex.getMessage());
        }   
        return inscripciones;
    }

   
    public boolean existeInscripcion(int idAlumno, int idMateria, int anioLectivo) {
        String sql = "SELECT COUNT(*) as total FROM inscripcion " +
                     "WHERE idAlumno = ? AND idMateria = ? AND anio_lectivo = ?";
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ps.setInt(1, idAlumno);
            ps.setInt(2, idMateria);
            ps.setInt(3, anioLectivo);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al verificar inscripción: " + ex.getMessage());
        }
        return false;
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BBDD;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class DAOAlumno {
    
    public void altaAlumno(Alumno a) throws SQLException{
        
        Conexion conector = new Conexion();
        String sql = "INSERT INTO alumnos (nombre, apellido, edad) Values (?,?,?)";
        PreparedStatement ps = conector.getConn().prepareStatement(sql);
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellido());
            ps.setDouble(3, a.getEdad());
            ps.executeUpdate();
    }
    public ArrayList<Alumno> getAll() throws SQLException{
        ArrayList<Alumno> listaAlumnos = new ArrayList();
        Conexion conector = new Conexion();
        Statement stmt = conector.getConn().createStatement();
        String sql = "SELECT * FROM alumnos";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            listaAlumnos.add(new Alumno(rs.getInt("id"),rs.getString("apellido"),rs.getString("nombre"),rs.getInt("edad")));
        }
        rs.close();
        stmt.close();
        conector.getConn().close();
        return listaAlumnos;
    }
    public ArrayList<Alumno> getOne(String apellido) throws SQLException{
        ArrayList<Alumno> listaAlumnos = new ArrayList();
        Conexion conector = new Conexion();
        Statement stmt = conector.getConn().createStatement();
        String sql = "SELECT * FROM alumnos where apellido='" + apellido + "'";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            listaAlumnos.add(new Alumno(rs.getInt("id"),rs.getString("nombre"),rs.getString("apellido"),rs.getInt("edad")));
        }
        rs.close();
        stmt.close();
        conector.getConn().close();
        return listaAlumnos;
    }
}

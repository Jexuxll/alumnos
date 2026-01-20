/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BBDD;

import java.sql.SQLException;
import java.util.ArrayList;


public class FachadaBBDD {
    
    DAOAlumno f = new DAOAlumno();
        public void altaAlumno(Alumno a) throws SQLException{
        f.altaAlumno(a);
        }
        public ArrayList<Alumno> getAll() throws SQLException{
        return f.getAll();
        }
        public ArrayList<Alumno> getOne(String apellido) throws SQLException{
        return f.getOne(apellido);
        }
}

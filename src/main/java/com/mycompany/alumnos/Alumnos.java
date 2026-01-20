/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.alumnos;

import BBDD.Alumno;
import BBDD.FachadaBBDD;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Alumnos {

    public static void main(String[] args){


        try {
            FachadaBBDD f = new FachadaBBDD();
            for(Alumno a: f.getOne("Ruiz")){
                System.out.println(a.toString());
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        

        
    }
}

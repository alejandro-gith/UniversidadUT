package org.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import org.example.config.Conexion;
import org.example.modelo.Profesor;

public class ProfesorDAO {

    public ProfesorDAO() {
        super();
    }


    public boolean registrarProfesor(Profesor profesor) {
        boolean registrado = false;
        String sql = "INSERT INTO profesores (nomEmpleado, nombre, curp, puesto, sueldo) VALUES (?,?,?,?,?)";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement stm = conexion.prepareStatement(sql);
        ) {
            stm.setInt(1, profesor.getNumEmpleado());
            stm.setString(2, profesor.getNombre()); // Heredado de PersonaUT
            stm.setString(3, profesor.getCurp());   // Heredado de PersonaUT
            stm.setString(4, profesor.getDepartamento());
            stm.setDouble(5, profesor.getSalario());

            int filasAfectadas = stm.executeUpdate();
            if (filasAfectadas > 0) {
                registrado = true;
                System.out.println("Profesor registrado correctamente en la Base de Datos.");
            }
        } catch (SQLException err) {
            System.out.println("Error al registrar profesor: " + err.getMessage());
        }

        return registrado;
    }


    public ArrayList<Profesor> extraerProfesores() {
        ArrayList<Profesor> profesores = new ArrayList<>();
        String sql = "SELECT * FROM profesores";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement stm = conexion.prepareStatement(sql);
        ) {
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Profesor prof = new Profesor();
                prof.setNumEmpleado(rs.getInt("nomEmpleado"));
                prof.setNombre(rs.getString("nombre"));
                prof.setCurp(rs.getString("curp"));
                prof.setDepartamento(rs.getString("puesto"));
                prof.setSalario(rs.getDouble("sueldo"));
                profesores.add(prof);
            }
        } catch (SQLException err) {
            System.out.println("Error al extraer profesores: " + err.getMessage());
        }

        return profesores;
    }
}